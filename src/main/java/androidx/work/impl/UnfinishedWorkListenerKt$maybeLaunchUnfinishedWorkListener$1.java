package androidx.work.impl;

import android.util.Log;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import p000X.AbstractC43451vZ;
import p000X.AnonymousClass001;
import p000X.C08Q;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C101804pE;
import p000X.C7WO;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "androidx.work.impl.UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$1", m489f = "UnfinishedWorkListener.kt", i = {}, m490l = {59}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$1 extends C0NU implements C08Q {
    public /* synthetic */ long J$0;
    public /* synthetic */ Object L$0;
    public int label;

    public UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$1(InterfaceC09350Kg interfaceC09350Kg) {
        super(4, interfaceC09350Kg);
    }

    @Override // p000X.C08Q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        long jA07 = AnonymousClass001.A07(obj3);
        UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$1 unfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$1 = new UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$1((InterfaceC09350Kg) obj4);
        unfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$1.L$0 = obj2;
        unfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$1.J$0 = jA07;
        return unfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$1.invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            Throwable th = (Throwable) this.L$0;
            long j = this.J$0;
            C101804pE.A01();
            Log.e(C7WO.A01, "Cannot check for unfinished work", th);
            long jMin = Math.min(j * LocationComponentOptions.STALE_STATE_DELAY_MS, C7WO.A00);
            this.label = 1;
            if (AbstractC43451vZ.A01(this, jMin) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return true;
    }
}
