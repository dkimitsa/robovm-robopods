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
/*<visibility>*/public/*</visibility>*/ interface /*<name>*/IANativeAdDelegate/*</name>*/ 
    /*<implements>*/extends NSObjectProtocol/*</implements>*/ {

    /*<ptr>*/
    /*</ptr>*/
    /*<bind>*/
    /*</bind>*/
    /*<constants>*//*</constants>*/
    /*<properties>*/
    
    /*</properties>*/
    /*<methods>*/
    @Method(selector = "iaParentViewControllerForAdSpot:")
    UIViewController iaParentViewControllerForAdSpot(IANativeAdSpot adSpot);
    @Method(selector = "iaNativeAdDidReceiveClick:origin:")
    void iaNativeAdDidReceiveClick(IANativeAdSpot adSpot, String origin);
    @Method(selector = "iaNativeAdWillLogImpression:")
    void iaNativeAdWillLogImpression(IANativeAdSpot adSpot);
    @Method(selector = "iaNativeAdWillOpenExternalApp:")
    void iaNativeAdWillOpenExternalApp(IANativeAdSpot adSpot);
    @Method(selector = "iaNativeAdDidExpire:")
    void iaNativeAdDidExpire(IANativeAdSpot adSpot);
    @Method(selector = "iaNativeAdWillPresentFullscreen:")
    void iaNativeAdWillPresentFullscreen(IANativeAdSpot adSpot);
    @Method(selector = "iaNativeAdDidPresentFullscreen:")
    void iaNativeAdDidPresentFullscreen(IANativeAdSpot adSpot);
    @Method(selector = "iaNativeAdWillDismissFullscreen:")
    void iaNativeAdWillDismissFullscreen(IANativeAdSpot adSpot);
    @Method(selector = "iaNativeAdDidDismissFullscreen:")
    void iaNativeAdDidDismissFullscreen(IANativeAdSpot adSpot);
    @Method(selector = "iaNativeAdVideoCompleted:")
    void iaNativeAdVideoCompleted(IANativeAdSpot adSpot);
    @Method(selector = "iaNativeAd:videoInterruptedWithError:")
    void videoInterrupted(IANativeAdSpot adSpot, NSError error);
    @Method(selector = "iaNativeAd:videoDurationUpdated:")
    void videoDurationUpdated(IANativeAdSpot adSpot, double videoDuration);
    @Method(selector = "iaNativeAd:videoProgressUpdatedWithCurrentTime:totalTime:")
    void videoProgressUpdated(IANativeAdSpot adSpot, double currentTime, double totalTime);
    @Method(selector = "iaNativeAd:didLoadImageFromUrl:")
    void didLoadImageFromUrl(IANativeAdSpot adSpot, NSURL url);
    @Method(selector = "iaNativeAdSpot:didFailToLoadImageFromUrl:with:")
    void didFailToLoadImageFromUrl(IANativeAdSpot adSpot, NSURL didFailToLoadImageFromUrl, NSError error);
    /*</methods>*/
    /*<adapter>*/
    /*</adapter>*/
}
