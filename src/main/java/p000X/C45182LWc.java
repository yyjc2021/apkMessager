package p000X;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;

/* renamed from: X.LWc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45182LWc extends AbstractC90684La {

    /* renamed from: $t */
    public final int f2737$t;
    public final Object A00;

    public C45182LWc(Object obj, int i) {
        this.f2737$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK
    public void Bo3(Intent intent, Fragment fragment, int i, int i2) {
        if (4 - this.f2737$t == 0 && i == 1337) {
            C44887LAf c44887LAf = (C44887LAf) this.A00;
            ((C62082rd) c44887LAf.A02).A1U(this);
            if (i2 == -1) {
                C44887LAf.A00(intent, c44887LAf);
            }
        }
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK
    public void Bom(Bundle bundle, View view, Fragment fragment) {
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK
    public void Bpi(Fragment fragment, Fragment fragment2) {
        if (1 - this.f2737$t == 0) {
            C24750yX.A0G(fragment2, 1);
            if (fragment2 instanceof C34251de) {
                ((C34251de) fragment2).A1X((C137236bs) ((B6C) this.A00).composerContext$delegate.getValue());
            }
        }
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
    public void C05(Fragment fragment) {
        if (2 - this.f2737$t == 0) {
            NOm nOm = (NOm) this.A00;
            nOm.A0E.A01();
            nOm.A0L.A06("FETCH_PIN_API_FOR_P2P_PAYMENT");
        }
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK
    public void CJL(Fragment fragment) {
        if (this.f2737$t == 0) {
            ((NOy) this.A00).A02 = false;
        }
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK
    public void CQa(Fragment fragment) {
        if (this.f2737$t == 0) {
            NOy nOy = (NOy) this.A00;
            nOy.A02 = true;
            if (nOy.A04) {
                NOy.A01(nOy.A00, nOy);
            }
            if (nOy.A03) {
                NOy.A02(nOy.A01, nOy);
            }
        }
    }
}
