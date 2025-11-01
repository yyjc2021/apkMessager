package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Preconditions;

/* loaded from: classes7.dex */
public final class EH7 extends FGB {
    public boolean A00;
    public final int A01;
    public final int A02;
    public final EnumC143056mU A03;
    public final C30291EGv A04;
    public final Context A05;
    public final FbUserSession A06;
    public final L77 A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EH7(Context context, C0X0 c0x0, FbUserSession fbUserSession, EnumC143056mU enumC143056mU, C30291EGv c30291EGv, L77 l77, int i, int i2) {
        super(c0x0);
        C24750yX.A0G(c0x0, 1);
        this.A06 = fbUserSession;
        this.A05 = context;
        if (c30291EGv == null) {
            Preconditions.checkNotNull(c30291EGv);
            throw C0RU.createAndThrow();
        }
        this.A04 = c30291EGv;
        this.A07 = l77;
        this.A02 = i;
        this.A03 = enumC143056mU;
        this.A01 = i2;
    }

    @Override // p000X.EH8, p000X.C0X5
    public Parcelable A05() {
        Bundle bundle = (Bundle) super.A05();
        if (bundle != null) {
            bundle.putParcelableArray("states", null);
        }
        return bundle;
    }

    @Override // p000X.C0X5
    public int A0D() {
        return this.A04.A04();
    }

    @Override // p000X.C0X5
    public int A0E(Object obj) {
        int iA05;
        if (this.A00 || !(obj instanceof EGJ) || (iA05 = this.A04.A05(((EGJ) obj).A1X())) < 0) {
            return -2;
        }
        return iA05;
    }

    @Override // p000X.EH8, p000X.C0X5
    public Object A0F(ViewGroup viewGroup, int i) {
        Fragment fragment = (Fragment) super.A0F(viewGroup, i);
        C30291EGv c30291EGv = this.A04;
        if (c30291EGv != null && (fragment instanceof EGJ)) {
            ((EGJ) fragment).A0g = c30291EGv.A07;
        }
        return fragment;
    }

    @Override // p000X.EH8, p000X.C0X5
    public void A0G(ViewGroup viewGroup, Object obj, int i) {
        EGJ egj;
        super.A0G(viewGroup, obj, i);
        C30291EGv c30291EGv = this.A04;
        C30294EGz c30294EGzA07 = c30291EGv.A07(i);
        if (c30294EGzA07 != null && c30294EGzA07.A00 == 1 && (egj = (EGJ) ((Fragment) AbstractC07690Bw.A00(((EH8) this).A00, i))) != null) {
            egj.A1h(true);
        }
        for (int i2 = i - 1; i2 >= 0; i2--) {
            C30294EGz c30294EGzA072 = c30291EGv.A07(i2);
            if (c30294EGzA072 != null && c30294EGzA072.A00 == 1) {
                EGJ egj2 = (EGJ) ((Fragment) AbstractC07690Bw.A00(((EH8) this).A00, i2));
                if (egj2 == null) {
                    break;
                } else {
                    egj2.A1h(false);
                }
            }
        }
        while (true) {
            i++;
            if (i >= c30291EGv.A04()) {
                return;
            }
            C30294EGz c30294EGzA073 = c30291EGv.A07(i);
            if (c30294EGzA073 != null && c30294EGzA073.A00 == 1) {
                EGJ egj3 = (EGJ) ((Fragment) AbstractC07690Bw.A00(((EH8) this).A00, i));
                if (egj3 == null) {
                    return;
                } else {
                    egj3.A1h(false);
                }
            }
        }
    }

    @Override // p000X.EH8, p000X.C0X5
    public void A0H(ViewGroup viewGroup, Object obj, int i) {
        try {
            super.A0H(viewGroup, obj, i);
        } catch (Exception e) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Failed to destroy fragment. Exception:");
            sbA0k.append(e);
            sbA0k.append(", position:");
            C18960nH.A0J("MontageViewerThreadPagerAdapter", AbstractC93734aB.A1A(sbA0k, i), e);
        }
    }
}
