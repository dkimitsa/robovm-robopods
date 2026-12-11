/*
 * Copyright (C) 2013-2015 RoboVM AB
 * 
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * 
 *      http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.robovm.pods.inmobi.sdk;

/*<imports>*/
import java.io.*;
import java.nio.*;
import java.util.*;
import org.robovm.objc.*;
import org.robovm.objc.annotation.*;
import org.robovm.objc.block.*;
import org.robovm.rt.*;
import org.robovm.rt.annotation.*;
import org.robovm.rt.bro.*;
import org.robovm.rt.bro.annotation.*;
import org.robovm.rt.bro.ptr.*;
import org.robovm.apple.foundation.*;
import org.robovm.apple.uikit.*;
import org.robovm.apple.corelocation.*;
import org.robovm.apple.coregraphics.*;
import org.robovm.apple.coreanimation.*;
/*</imports>*/

/*<javadoc>*/

/*</javadoc>*/
/*<annotations>*/@Marshaler(ValuedEnum.AsMachineSizedSIntMarshaler.class)/*</annotations>*/
public enum /*<name>*/IMAnonymisationSignalKey/*</name>*/ implements ValuedEnum {
    /*<values>*/
    UidMap(0L),
    NovatiqHyperId(1L),
    UnifiedId(2L),
    ClientIp(3L),
    BootTime(4L),
    DeviceVolumeCreationDate(5L),
    Fingermark(6L),
    LatLongAccuracy(7L),
    LocationTimestamp(8L),
    LocationAllowed(9L),
    LocationGranularity(10L),
    ConnectedOperator(11L),
    IsoCountryCode(12L),
    CarrierName(13L),
    Age(14L),
    YearOfBirth(15L),
    Gender(16L),
    Location(17L),
    AgeGroup(18L),
    PostalCode(19L),
    AreaCode(20L),
    Interests(21L),
    Education(22L),
    Language(23L),
    UnifiedIdPhone(24L),
    UnifiedIdEmail(25L),
    UnifiedIdAge(26L),
    ClientIp6(27L),
    UbiquityTokenHash(28L),
    ClassifierContext(29L);
    /*</values>*/

    /*<bind>*/
    /*</bind>*/
    /*<constants>*//*</constants>*/
    /*<methods>*//*</methods>*/

    private final long n;

    private /*<name>*/IMAnonymisationSignalKey/*</name>*/(long n) { this.n = n; }
    public long value() { return n; }
    public static /*<name>*/IMAnonymisationSignalKey/*</name>*/ valueOf(long n) {
        for (/*<name>*/IMAnonymisationSignalKey/*</name>*/ v : values()) {
            if (v.n == n) {
                return v;
            }
        }
        throw new IllegalArgumentException("No constant with value " + n + " found in " 
            + /*<name>*/IMAnonymisationSignalKey/*</name>*/.class.getName());
    }
}
