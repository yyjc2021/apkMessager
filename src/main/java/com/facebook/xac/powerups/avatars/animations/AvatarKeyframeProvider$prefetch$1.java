package com.facebook.xac.powerups.avatars.animations;

import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC061004r;
import p000X.AbstractC43451vZ;
import p000X.AnonymousClass001;
import p000X.C03G;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C6X7;
import p000X.C6XB;
import p000X.C6XE;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.xac.powerups.avatars.animations.AvatarKeyframeProvider$prefetch$1", m489f = "AvatarKeyframeProvider.kt", i = {0}, m490l = {C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop}, m491m = "invokeSuspend", n = {"pendings"}, s = {"L$0"})
/* loaded from: classes4.dex */
public final class AvatarKeyframeProvider$prefetch$1 extends C0NU implements Function2 {
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ C6X7 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvatarKeyframeProvider$prefetch$1(C6X7 c6x7, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.this$0 = c6x7;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new AvatarKeyframeProvider$prefetch$1(this.this$0, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return new AvatarKeyframeProvider$prefetch$1(this.this$0, (InterfaceC09350Kg) obj2).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0095 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0093 -> B:8:0x001f). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C03G c03g;
        C6X7 c6x7;
        int i;
        int i2;
        ArrayList arrayList;
        C0AY c0ay = C0AY.A02;
        int i3 = this.label;
        if (i3 == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            c03g = new C03G();
            c03g.element = AbstractC061004r.A0D(C6XB.values());
            c6x7 = this.this$0;
            i = 10;
            i2 = 0;
            C6XB[] c6xbArr = (C6XB[]) ((Collection) c03g.element).toArray(new C6XB[0]);
            c6x7.A02(C6XE.A00, (C6XB[]) Arrays.copyOf(c6xbArr, c6xbArr.length));
            this.L$0 = c03g;
            this.L$1 = c6x7;
            this.I$0 = i;
            this.I$1 = i2;
            this.label = 1;
            if (AbstractC43451vZ.A01(this, 500L) == c0ay) {
            }
            C6XB[] c6xbArrValues = C6XB.values();
            arrayList = new ArrayList();
            while (i < r11) {
            }
            c03g.element = arrayList;
            if (!arrayList.isEmpty()) {
            }
            return C0Es.A00;
        }
        if (i3 != 1) {
            throw AnonymousClass001.A0N();
        }
        i2 = this.I$1;
        i = this.I$0;
        c6x7 = (C6X7) this.L$1;
        c03g = (C03G) this.L$0;
        if (obj instanceof C0AK) {
            C0AX.A01(obj);
        }
        C6XB[] c6xbArrValues2 = C6XB.values();
        arrayList = new ArrayList();
        for (C6XB c6xb : c6xbArrValues2) {
            if (!c6x7.A01.containsKey(new Integer(c6xb.resourceId))) {
                arrayList.add(c6xb);
            }
        }
        c03g.element = arrayList;
        if (!arrayList.isEmpty() || (i2 = i2 + 1) >= i) {
            return C0Es.A00;
        }
        C6XB[] c6xbArr2 = (C6XB[]) ((Collection) c03g.element).toArray(new C6XB[0]);
        c6x7.A02(C6XE.A00, (C6XB[]) Arrays.copyOf(c6xbArr2, c6xbArr2.length));
        this.L$0 = c03g;
        this.L$1 = c6x7;
        this.I$0 = i;
        this.I$1 = i2;
        this.label = 1;
        if (AbstractC43451vZ.A01(this, 500L) == c0ay) {
            return c0ay;
        }
        C6XB[] c6xbArrValues22 = C6XB.values();
        arrayList = new ArrayList();
        while (i < r11) {
        }
        c03g.element = arrayList;
        if (!arrayList.isEmpty()) {
        }
        return C0Es.A00;
    }
}
