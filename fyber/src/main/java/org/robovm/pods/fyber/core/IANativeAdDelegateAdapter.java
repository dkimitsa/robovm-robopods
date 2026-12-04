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
package org.robovm.pods.fyber.core;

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
import org.robovm.apple.coreanimation.*;
import org.robovm.apple.dispatch.*;
import org.robovm.apple.coregraphics.*;
/*</imports>*/

/*<javadoc>*/
/*</javadoc>*/
/*<annotations>*//*</annotations>*/
/*<visibility>*/public/*</visibility>*/ class /*<name>*/IANativeAdDelegateAdapter/*</name>*/ 
    extends /*<extends>*/NSObject/*</extends>*/ 
    /*<implements>*/implements IANativeAdDelegate/*</implements>*/ {

    /*<ptr>*/
    /*</ptr>*/
    /*<bind>*/
    /*</bind>*/
    /*<constants>*//*</constants>*/
    /*<constructors>*//*</constructors>*/
    /*<properties>*/
    
    /*</properties>*/
    /*<members>*//*</members>*/
    /*<methods>*/
    @NotImplemented("iaParentViewControllerForAdSpot:")
    public UIViewController iaParentViewControllerForAdSpot(IANativeAdSpot adSpot) { return null; }
    @NotImplemented("iaNativeAdDidReceiveClick:origin:")
    public void iaNativeAdDidReceiveClick(IANativeAdSpot adSpot, String origin) {}
    @NotImplemented("iaNativeAdWillLogImpression:")
    public void iaNativeAdWillLogImpression(IANativeAdSpot adSpot) {}
    @NotImplemented("iaNativeAdWillOpenExternalApp:")
    public void iaNativeAdWillOpenExternalApp(IANativeAdSpot adSpot) {}
    @NotImplemented("iaNativeAdDidExpire:")
    public void iaNativeAdDidExpire(IANativeAdSpot adSpot) {}
    @NotImplemented("iaNativeAdWillPresentFullscreen:")
    public void iaNativeAdWillPresentFullscreen(IANativeAdSpot adSpot) {}
    @NotImplemented("iaNativeAdDidPresentFullscreen:")
    public void iaNativeAdDidPresentFullscreen(IANativeAdSpot adSpot) {}
    @NotImplemented("iaNativeAdWillDismissFullscreen:")
    public void iaNativeAdWillDismissFullscreen(IANativeAdSpot adSpot) {}
    @NotImplemented("iaNativeAdDidDismissFullscreen:")
    public void iaNativeAdDidDismissFullscreen(IANativeAdSpot adSpot) {}
    @NotImplemented("iaNativeAdVideoCompleted:")
    public void iaNativeAdVideoCompleted(IANativeAdSpot adSpot) {}
    @NotImplemented("iaNativeAd:videoInterruptedWithError:")
    public void videoInterrupted(IANativeAdSpot adSpot, NSError error) {}
    @NotImplemented("iaNativeAd:videoDurationUpdated:")
    public void videoDurationUpdated(IANativeAdSpot adSpot, double videoDuration) {}
    @NotImplemented("iaNativeAd:videoProgressUpdatedWithCurrentTime:totalTime:")
    public void videoProgressUpdated(IANativeAdSpot adSpot, double currentTime, double totalTime) {}
    @NotImplemented("iaNativeAd:didLoadImageFromUrl:")
    public void didLoadImageFromUrl(IANativeAdSpot adSpot, NSURL url) {}
    @NotImplemented("iaNativeAdSpot:didFailToLoadImageFromUrl:with:")
    public void didFailToLoadImageFromUrl(IANativeAdSpot adSpot, NSURL didFailToLoadImageFromUrl, NSError error) {}
    /*</methods>*/
}
