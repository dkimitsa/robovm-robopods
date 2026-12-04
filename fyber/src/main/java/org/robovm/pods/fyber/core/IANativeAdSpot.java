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
/*<annotations>*/@Library(Library.INTERNAL) @NativeClass("IASDKCore.IANativeAdSpot")/*</annotations>*/
/*<visibility>*/public/*</visibility>*/ class /*<name>*/IANativeAdSpot/*</name>*/ 
    extends /*<extends>*/NSObject/*</extends>*/ 
    /*<implements>*/implements DTXNativeImageContentDelegate, IAVideoContentDelegate, IAUnitDelegate/*</implements>*/ {

    /*<ptr>*/public static class IANativeAdSpotPtr extends Ptr<IANativeAdSpot, IANativeAdSpotPtr> {}/*</ptr>*/
    /*<bind>*/static { ObjCRuntime.bind(IANativeAdSpot.class); }/*</bind>*/
    /*<constants>*//*</constants>*/
    /*<constructors>*/
    protected IANativeAdSpot() {}
    protected IANativeAdSpot(Handle h, long handle) { super(h, handle); }
    protected IANativeAdSpot(SkipInit skipInit) { super(skipInit); }
    /*</constructors>*/
    /*<properties>*/
    @Property(selector = "adRequest")
    public native IAAdRequest getAdRequest();
    @Property(selector = "userInfo")
    public native NSDictionary<NSString, ?> getUserInfo();
    @Property(selector = "privacyIconPosition")
    public native IANativeAdPrivacyIconPosition getPrivacyIconPosition();
    @Property(selector = "delegate")
    public native IANativeAdDelegate getDelegate();
    @Property(selector = "setDelegate:", strongRef = true)
    public native void setDelegate(IANativeAdDelegate v);
    @Property(selector = "spotId")
    public native String getSpotId();
    @Property(selector = "muteVideo")
    public native boolean isMuteVideo();
    @Property(selector = "setMuteVideo:")
    public native void setMuteVideo(boolean v);
    /*</properties>*/
    /*<members>*//*</members>*/
    /*<methods>*/
    @Method(selector = "loadAdWithMarkup:withCompletion:")
    public native void loadAd(String adMarkup, @Block VoidBlock2<IANativeAdAssets, NSError> completion);
    @Method(selector = "loadAdWithMarkup:withWatermarkData:withCompletion:")
    public native void loadAd(String adMarkup, NSData watermarkData, @Block VoidBlock2<IANativeAdAssets, NSError> completion);
    @Method(selector = "build:")
    public static native IANativeAdSpot build(@Block VoidBlock1<IANativeAdSpotBuilder> builder);
    @Method(selector = "nativeImage:loadedImageFromURL:")
    public native void loadedImage(DTXNativeImageContentController nativeImageContentController, NSURL url);
    @Method(selector = "nativeImage:failedToLoadImageFromURL:error:")
    public native void failedToLoadImage(DTXNativeImageContentController nativeImageContentController, NSURL url, NSError error);
    @Method(selector = "IAVideoCompleted:")
    public native void videoCompleted(IAVideoContentController contentController);
    @Method(selector = "IAVideoContentController:videoInterruptedWithError:")
    public native void videoInterrupted(IAVideoContentController contentController, NSError error);
    @Method(selector = "IAVideoContentController:videoDurationUpdated:")
    public native void videoDurationUpdated(IAVideoContentController contentController, double videoDuration);
    @Method(selector = "IAVideoContentController:videoProgressUpdatedWithCurrentTime:totalTime:")
    public native void videoProgressUpdated(IAVideoContentController contentController, double currentTime, double totalTime);
    @Method(selector = "IAParentViewControllerForUnitController:")
    public native UIViewController IAParentViewControllerForUnitController(IAUnitController unitController);
    @Method(selector = "IAAdDidReceiveClick:")
    public native void IAAdDidReceiveClick(IAUnitController unitController);
    @Method(selector = "IAAdWillLogImpression:")
    public native void IAAdWillLogImpression(IAUnitController unitController);
    @Method(selector = "IAUnitControllerWillOpenExternalApp:")
    public native void IAUnitControllerWillOpenExternalApp(IAUnitController unitController);
    @Method(selector = "IAAdDidExpire:")
    public native void IAAdDidExpire(IAUnitController unitController);
    @Method(selector = "IAUnitControllerWillPresentFullscreen:")
    public native void IAUnitControllerWillPresentFullscreen(IAUnitController unitController);
    @Method(selector = "IAUnitControllerDidPresentFullscreen:")
    public native void IAUnitControllerDidPresentFullscreen(IAUnitController unitController);
    @Method(selector = "IAUnitControllerWillDismissFullscreen:")
    public native void IAUnitControllerWillDismissFullscreen(IAUnitController unitController);
    @Method(selector = "IAUnitControllerDidDismissFullscreen:")
    public native void IAUnitControllerDidDismissFullscreen(IAUnitController unitController);
    @Method(selector = "IAAdDidReward:")
    public native void IAAdDidReward(IAUnitController unitController);
    /*</methods>*/
}
