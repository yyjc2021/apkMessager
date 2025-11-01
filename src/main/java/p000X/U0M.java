package p000X;

import com.facebook.messaging.common.bitmaps.BitmapExtKt;
import com.mapbox.mapboxsdk.style.layers.Property;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.facebook.messaging.common.bitmaps.BitmapExtKt", m489f = "BitmapExt.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, m490l = {203, 217}, m491m = "dilate", n = {"pixels", "pingPongPixels", Property.ICON_TEXT_FIT_WIDTH, Property.ICON_TEXT_FIT_HEIGHT, "times", "time", "pixels", "pingPongPixels", Property.ICON_TEXT_FIT_WIDTH, Property.ICON_TEXT_FIT_HEIGHT, "times", "time"}, s = {"L$0", "L$1", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes11.dex */
public final class U0M extends C0M7 {
    public int I$0;
    public int I$1;
    public int I$2;
    public int I$3;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;

    public U0M(InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return BitmapExtKt.A04(this, null, 0, 0, 0);
    }
}
