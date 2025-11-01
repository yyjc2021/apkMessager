package p000X;

import com.facebook.messaging.common.bitmaps.BitmapExtKt;
import com.mapbox.mapboxsdk.style.layers.Property;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.facebook.messaging.common.bitmaps.BitmapExtKt", m489f = "BitmapExt.kt", i = {0, 0, 0, 0, 1, 1, 1}, m490l = {75, 98}, m491m = "getMaskOutline", n = {"pixels", "outlineWidth", Property.ICON_TEXT_FIT_WIDTH, Property.ICON_TEXT_FIT_HEIGHT, "pixels", Property.ICON_TEXT_FIT_WIDTH, Property.ICON_TEXT_FIT_HEIGHT}, s = {"L$0", "I$0", "I$1", "I$2", "L$0", "I$0", "I$1"})
/* loaded from: classes11.dex */
public final class U0K extends C0M7 {
    public int I$0;
    public int I$1;
    public int I$2;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;

    public U0K(InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return BitmapExtKt.A02(null, this, 0);
    }
}
