package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.AmD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22473AmD implements InterfaceC12750aj {

    /* renamed from: $t */
    public final int f938$t;
    public final Object A00;

    public C22473AmD(Object obj, int i) {
        this.f938$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        C147966v7 c147966v7;
        Context context;
        Fragment fragment;
        C125525vW c125525vW;
        C140636i0 c140636i0;
        switch (this.f938$t) {
            case 0:
                C6i1 c6i1 = (C6i1) this.A00;
                ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
                c147966v7 = (C147966v7) AbstractC272018e.A05(81946);
                context = c6i1.A00;
                fragment = c6i1.A03;
                c125525vW = (C125525vW) C273418w.A0D(c6i1.A06);
                c140636i0 = c6i1;
                break;
            case 1:
                C4r c4r = (C4r) this.A00;
                ImmutableSet immutableSet2 = AbstractC22421AlL.A1Z;
                c147966v7 = (C147966v7) AbstractC272018e.A05(81946);
                context = c4r.A00;
                fragment = c4r.A03;
                c125525vW = c4r.A0G;
                c140636i0 = c4r;
                break;
            case 2:
                C140636i0 c140636i02 = (C140636i0) this.A00;
                ImmutableSet immutableSet3 = AbstractC22421AlL.A1Z;
                c147966v7 = (C147966v7) AbstractC272018e.A05(81946);
                context = c140636i02.A02;
                fragment = c140636i02.A05;
                c125525vW = c140636i02.A0b;
                c140636i0 = c140636i02;
                break;
            case 3:
                return ((FbUserSessionImpl) C1BN.A08(AbstractC272018e.A05(65552))).A00;
            case 4:
                return AbstractC272018e.A05(65560);
            default:
                return AbstractC272018e.A07(FbInjector.A00(), 66264);
        }
        ThreadKey threadKey = ((AbstractC22421AlL) c140636i0).A0a;
        return AbstractC147976v8.A00(context, c125525vW.A03(context, threadKey, c140636i0.A11() ? null : AbstractC22421AlL.A1Z), fragment, threadKey, c147966v7);
    }
}
