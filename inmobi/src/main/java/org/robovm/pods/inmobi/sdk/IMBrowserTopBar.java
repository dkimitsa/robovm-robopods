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
/*<annotations>*/@Library(Library.INTERNAL) @NativeClass("InMobiSDK.IMBrowserTopBar")/*</annotations>*/
/*<visibility>*/public/*</visibility>*/ class /*<name>*/IMBrowserTopBar/*</name>*/ 
    extends /*<extends>*/UIView/*</extends>*/ 
    /*<implements>*//*</implements>*/ {

    /*<ptr>*/public static class IMBrowserTopBarPtr extends Ptr<IMBrowserTopBar, IMBrowserTopBarPtr> {}/*</ptr>*/
    /*<bind>*/static { ObjCRuntime.bind(IMBrowserTopBar.class); }/*</bind>*/
    /*<constants>*//*</constants>*/
    /*<constructors>*/
    public IMBrowserTopBar() {}
    protected IMBrowserTopBar(Handle h, long handle) { super(h, handle); }
    protected IMBrowserTopBar(SkipInit skipInit) { super(skipInit); }
    @Method(selector = "initWithCloseDelaySecs:showsProgressBar:")
    public IMBrowserTopBar(double closeDelaySecs, boolean showsProgressBar) { super((SkipInit) null); initObject(init(closeDelaySecs, showsProgressBar)); }
    /*</constructors>*/
    /*<properties>*/
    @Property(selector = "delegate")
    public native IMBrowserTopBarDelegate getDelegate();
    @Property(selector = "setDelegate:", strongRef = true)
    public native void setDelegate(IMBrowserTopBarDelegate v);
    @Property(selector = "showsProgressBar")
    public native boolean showsProgressBar();
    @WeaklyLinked
    @Property(selector = "layerClass")
    public static native Class<? extends CALayer> getLayerClass();
    /*</properties>*/
    /*<members>*//*</members>*/
    /*<methods>*/
    @Method(selector = "initWithCloseDelaySecs:showsProgressBar:")
    protected native @Pointer long init(double closeDelaySecs, boolean showsProgressBar);
    @Method(selector = "traitCollectionDidChange:")
    public native void traitCollectionDidChange(UITraitCollection previousTraitCollection);
    @Method(selector = "updateURL:")
    public native void updateURL(String urlString);
    @Method(selector = "setProgress:animated:")
    public native void setProgress(float progress, boolean animated);
    @Method(selector = "startCloseButtonDelay")
    public native void startCloseButtonDelay();
    /**
     * @since Available in iOS 9.0 and later.
     */
    @Method(selector = "userInterfaceLayoutDirectionForSemanticContentAttribute:")
    public static native UIUserInterfaceLayoutDirection getUserInterfaceLayoutDirection(UISemanticContentAttribute attribute);
    /**
     * @since Available in iOS 10.0 and later.
     */
    @Method(selector = "userInterfaceLayoutDirectionForSemanticContentAttribute:relativeToLayoutDirection:")
    public static native UIUserInterfaceLayoutDirection getUserInterfaceLayoutDirection(UISemanticContentAttribute semanticContentAttribute, UIUserInterfaceLayoutDirection layoutDirection);
    /*</methods>*/
}
