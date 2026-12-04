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
/*<annotations>*/@Library(Library.INTERNAL) @NativeClass("InMobiSDK.InMobiContentClassifier")/*</annotations>*/
/*<visibility>*/public/*</visibility>*/ class /*<name>*/InMobiContentClassifier/*</name>*/ 
    extends /*<extends>*/NSObject/*</extends>*/ 
    /*<implements>*//*</implements>*/ {

    /*<ptr>*/public static class InMobiContentClassifierPtr extends Ptr<InMobiContentClassifier, InMobiContentClassifierPtr> {}/*</ptr>*/
    /*<bind>*/static { ObjCRuntime.bind(InMobiContentClassifier.class); }/*</bind>*/
    /*<constants>*//*</constants>*/
    /*<constructors>*/
    public InMobiContentClassifier() {}
    protected InMobiContentClassifier(Handle h, long handle) { super(h, handle); }
    protected InMobiContentClassifier(SkipInit skipInit) { super(skipInit); }
    @Method(selector = "initWithDelegate:")
    public InMobiContentClassifier(InMobiContentClassifierDelegate delegate) { super((SkipInit) null); initObject(init(delegate)); }
    /*</constructors>*/
    /*<properties>*/
    @Property(selector = "delegate")
    public native InMobiContentClassifierDelegate getDelegate();
    @Property(selector = "setDelegate:", strongRef = true)
    public native void setDelegate(InMobiContentClassifierDelegate v);
    @Property(selector = "isReady")
    public native boolean isReady();
    /*</properties>*/
    /*<members>*//*</members>*/
    /*<methods>*/
    @Method(selector = "initWithDelegate:")
    protected native @Pointer long init(InMobiContentClassifierDelegate delegate);
    @Method(selector = "classifyWithContent:")
    public native void classify(InMobiContent content);
    @Method(selector = "errorDomain")
    public static native String errorDomain();
    @Method(selector = "resetContext")
    public static native void resetContext();
    /*</methods>*/
}
