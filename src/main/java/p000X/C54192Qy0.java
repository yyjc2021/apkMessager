package p000X;

import androidx.lifecycle.LegacySavedStateHandleController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.savedstate.SavedStateRegistry;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Qy0 */
/* loaded from: classes10.dex */
public final class C54192Qy0 implements LifecycleEventObserver, LifecycleObserver {

    /* renamed from: $t */
    public final int f3150$t;
    public Object A00;
    public final Object A01;

    public C54192Qy0(KPF kpf) {
        this.f3150$t = 4;
        this.A01 = kpf;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws NoSuchMethodException, SecurityException {
        Number number;
        C54037Qmk c54037Qmk;
        switch (this.f3150$t) {
            case 0:
                C24750yX.A0G(event, 1);
                if (event == Lifecycle.Event.ON_START) {
                    ((Lifecycle) this.A01).removeObserver(this);
                    ((SavedStateRegistry) this.A00).A02(LegacySavedStateHandleController.OnRecreation.class);
                    break;
                }
                break;
            case 1:
                AbstractC53762QaX abstractC53762QaX = (AbstractC53762QaX) this.A01;
                C54193Qy1 c54193Qy1 = (C54193Qy1) this.A00;
                C24750yX.A0J(lifecycleOwner, event);
                if (event == Lifecycle.Event.ON_RESUME && AbstractC53762QaX.A03(abstractC53762QaX).contains(c54193Qy1)) {
                    abstractC53762QaX.A04().A02(c54193Qy1);
                }
                if (event == Lifecycle.Event.ON_DESTROY) {
                    abstractC53762QaX.A04().A02(c54193Qy1);
                    break;
                }
                break;
            case 2:
                C51327Oqf c51327Oqf = (C51327Oqf) this.A01;
                if (!c51327Oqf.A07.A1S()) {
                    lifecycleOwner.getLifecycle().removeObserver(this);
                    C51545OvB c51545OvB = (C51545OvB) this.A00;
                    if (c51545OvB.A0I.isAttachedToWindow()) {
                        c51327Oqf.A0K(c51545OvB);
                        break;
                    }
                }
                break;
            case 3:
                C24750yX.A0G(event, 1);
                if (event == Lifecycle.Event.ON_DESTROY) {
                    ((C34195GBy) this.A00).A01((Function1) this.A01);
                    break;
                }
                break;
            default:
                C24750yX.A0G(event, 1);
                if (event == Lifecycle.Event.ON_PAUSE) {
                    KPF kpf = (KPF) this.A01;
                    C54037Qmk c54037Qmk2 = kpf.A00;
                    this.A00 = c54037Qmk2 != null ? Float.valueOf(C54037Qmk.A00(c54037Qmk2).A0U) : null;
                    C54037Qmk c54037Qmk3 = kpf.A00;
                    if (c54037Qmk3 != null) {
                        C54037Qmk.A00(c54037Qmk3).A0V(XplatRemoteAsset.UNKNOWN, 0.0f);
                    }
                }
                if (event == Lifecycle.Event.ON_RESUME && (number = (Number) this.A00) != null && number.floatValue() > 0.0f && (c54037Qmk = ((KPF) this.A01).A00) != null) {
                    C54037Qmk.A00(c54037Qmk).A0V(XplatRemoteAsset.UNKNOWN, 1.0f);
                    break;
                }
                break;
        }
    }

    public C54192Qy0(Object obj, Object obj2, int i) {
        this.f3150$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }
}
