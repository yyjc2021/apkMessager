package com.facebook.messaging.sharing.contentdiscovery.bottomsheet;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.contentdiscovery.model.LifeEvent;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.io.Serializable;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC34275GFy;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C1083656w;
import p000X.C158027b5;
import p000X.C18P;
import p000X.C1GB;
import p000X.C22945AuI;
import p000X.C22957AuU;
import p000X.C24750yX;
import p000X.C26D;
import p000X.C26u;
import p000X.C273418w;
import p000X.C2SW;
import p000X.C2SY;
import p000X.C31351Sk;
import p000X.C41681s6;
import p000X.C44241wy;
import p000X.C45761zk;
import p000X.C5D0;
import p000X.ECF;
import p000X.ECG;
import p000X.EnumC34131dQ;
import p000X.EnumC44251wz;
import p000X.FL5;
import p000X.Gv2;
import p000X.Gv5;
import p000X.InterfaceC36384HQj;
import p000X.UBW;

/* loaded from: classes7.dex */
public final class LifeEventsBottomSheetDialogFragment extends MigBottomSheetDialogFragment {
    public ThreadKey A00;
    public InterfaceC36384HQj A01;
    public FL5 A02;
    public LifeEvent A03;
    public MigColorScheme A04;
    public ImmutableList.Builder A05;
    public C45761zk A06;
    public final C273418w A07 = ECG.A0L();

    private final void A06(EnumC34131dQ enumC34131dQ, C41681s6 c41681s6, UBW ubw, int i, int i2) {
        String str;
        ImmutableList.Builder builder = this.A05;
        if (builder != null) {
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            c1083656wA0c.A08(c41681s6.A0P(i));
            c1083656wA0c.A0A = c41681s6.A0P(i2);
            C158027b5 c158027b5 = C5D0.A05;
            Context contextA00 = C41681s6.A00(c41681s6);
            C45761zk c45761zk = this.A06;
            if (c45761zk == null) {
                str = "migIconResolver";
            } else {
                int iA04 = c45761zk.A04(enumC34131dQ);
                MigColorScheme migColorScheme = this.A04;
                str = "colorscheme";
                if (migColorScheme != null) {
                    c1083656wA0c.A03 = c158027b5.A02(contextA00, "", iA04, migColorScheme.B7P());
                    c1083656wA0c.A04 = ubw;
                    MigColorScheme migColorScheme2 = this.A04;
                    if (migColorScheme2 != null) {
                        c1083656wA0c.A05(migColorScheme2);
                        AbstractC22354AkF.A1V(c1083656wA0c, builder);
                        return;
                    }
                }
            }
        } else {
            str = "bottomSheetItems";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        String str;
        C24750yX.A0G(c41681s6, 0);
        this.A04 = A1U();
        this.A06 = AbstractC93754aD.A0O();
        C273418w.A0G(this.A07);
        boolean zA00 = C31351Sk.A00();
        this.A05 = ImmutableList.builder();
        if (!zA00) {
            A06(EnumC34131dQ.A50, c41681s6, Gv5.A03(this, 97), 2132024675, 2132024674);
        }
        A06(EnumC34131dQ.A31, c41681s6, Gv5.A03(this, 98), 2132024673, 2132024672);
        A06(EnumC34131dQ.A16, c41681s6, new Gv2(C18P.A0L(this), this, 25), 2132024671, 2132024670);
        LifeEvent lifeEvent = this.A03;
        if (lifeEvent == null) {
            str = "lifeEvent";
        } else {
            if (AbstractC34275GFy.A00(lifeEvent.A00) != 1) {
                Gv5 gv5A03 = Gv5.A03(this, 99);
                int i = 2132024677;
                int i2 = 2132024676;
                if (zA00) {
                    i = 2132022918;
                    i2 = 2132022917;
                }
                A06(EnumC34131dQ.A1h, c41681s6, gv5A03, i, i2);
            }
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            C22957AuU c22957AuUA05 = C22945AuI.A05(c41681s6);
            c22957AuUA05.A0K();
            ImmutableList.Builder builder = this.A05;
            if (builder != null) {
                c22957AuUA05.A2O(builder.build());
                C2SW c2sw = new C2SW();
                c2sw.A07 = new C2SY(new C44241wy(null, null, null, EnumC44251wz.A04, null, null, 2.0f, 0, 0, 0, false, false, false, false, true), null, null, false, false);
                c22957AuUA05.A01.A02 = c2sw.ACS();
                c22957AuUA05.A0D();
                return AbstractC165607oQ.A0X(c26uA01, c22957AuUA05.A01);
            }
            str = "bottomSheetItems";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        Serializable serializable;
        Parcelable parcelable;
        int iA02 = C0DX.A02(-369081962);
        super.onCreate(bundle);
        Bundle bundle2 = this.mArguments;
        ThreadKey threadKeyA0T = bundle2 != null ? AbstractC22355AkG.A0T(bundle2) : null;
        if (threadKeyA0T != null) {
            this.A00 = threadKeyA0T;
            Bundle bundle3 = this.mArguments;
            if (bundle3 == null || (serializable = bundle3.getSerializable("surface")) == null) {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = -1661928252;
            } else {
                this.A02 = (FL5) serializable;
                Bundle bundle4 = this.mArguments;
                if (bundle4 != null && (parcelable = bundle4.getParcelable("life_event")) != null) {
                    this.A03 = (LifeEvent) parcelable;
                    C0DX.A08(1064241814, iA02);
                    return;
                } else {
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = -736541445;
                }
            }
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 1155552606;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        String str;
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        ThreadKey threadKey = this.A00;
        if (threadKey == null) {
            str = "threadKey";
        } else {
            ECF.A1K(bundle, threadKey);
            FL5 fl5 = this.A02;
            str = "surface";
            if (fl5 != null) {
                bundle.putSerializable("surface", fl5);
                LifeEvent lifeEvent = this.A03;
                if (lifeEvent != null) {
                    bundle.putParcelable("life_event", lifeEvent);
                    return;
                }
                str = "lifeEvent";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
