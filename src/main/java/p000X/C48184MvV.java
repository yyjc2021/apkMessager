package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.common.locale.Country;
import com.facebook.payments.p2p.model.PaymentCard;
import com.google.common.collect.ImmutableList;

/* renamed from: X.MvV, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48184MvV {
    public final Fragment A00;
    public final Country A01;
    public final LBG A02;
    public final PaymentCard A03;
    public final MH2 A04;
    public final ImmutableList A05;
    public final String A06;
    public final boolean A07;

    public C48184MvV(Fragment fragment, Country country, LBG lbg, PaymentCard paymentCard, MH2 mh2, ImmutableList immutableList, String str, boolean z) {
        this.A03 = paymentCard;
        this.A05 = immutableList;
        this.A00 = fragment;
        this.A02 = lbg;
        this.A06 = str;
        this.A04 = mh2;
        this.A01 = country;
        this.A07 = z;
    }
}
