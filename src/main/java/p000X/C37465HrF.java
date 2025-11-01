package p000X;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.shared.nux.data.MetaAINuxRepository;
import redex.C$StoreFenceHelper;

/* renamed from: X.HrF, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37465HrF extends ViewModel {
    public Application A00;
    public Bundle A01;
    public AnonymousClass473 A02;
    public C41782JnS A03;
    public C41803Jns A04;
    public MetaAILoggingParams A05;
    public MetaAINuxRepository A06;
    public EnumC39908Iwr A07;
    public Integer A08;
    public String A09;
    public String A0A;
    public C0WC A0B;
    public C0WF A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;

    public static final EnumC40067Izh A00(C37465HrF c37465HrF) {
        switch (c37465HrF.A07.ordinal()) {
            case 0:
            case 1:
            case 7:
            case 9:
            case 10:
            case 11:
            case 12:
                return EnumC40067Izh.CREATE;
            case 2:
            case 3:
            case 6:
                return EnumC40067Izh.WRITE;
            case 4:
            case 5:
                return EnumC40067Izh.EDIT;
            case 8:
                return EnumC40067Izh.MUSIC;
            default:
                throw C18N.A16();
        }
    }

    public static final EnumC56836SXz A01(C37465HrF c37465HrF) {
        switch (c37465HrF.A07.ordinal()) {
            case 0:
            case 4:
            case 5:
                return TIM.A00(ImagineSource.valueOf(c37465HrF.A09));
            case 1:
                return EnumC56836SXz.A0A;
            case 2:
            case 3:
            case 6:
                return AbstractC41151Jd0.A00(AbstractC41152Jd1.A00(c37465HrF.A09));
            case 7:
                return EnumC56836SXz.A0i;
            case 8:
                String str = c37465HrF.A09;
                if (!str.equals("FB_STORIES_CREATION")) {
                    throw AnonymousClass001.A0L(str);
                }
                C24750yX.A0G(C0RG.A00, 0);
                return EnumC56836SXz.A08;
            case 9:
            case 10:
            case 11:
            case 12:
                return EnumC56836SXz.A09;
            default:
                throw C18N.A16();
        }
    }

    public static final void A02(C37465HrF c37465HrF) {
        if (c37465HrF.A07 == EnumC39908Iwr.A09) {
            C24750yX.A0G(c37465HrF.A02, 0);
        }
    }

    public static final boolean A03(C37465HrF c37465HrF) {
        if (!A06(c37465HrF)) {
            return false;
        }
        String str = c37465HrF.A09;
        return AbstractC41152Jd1.A00(str) == C0RG.A00 || AbstractC41152Jd1.A00(str) == C0RG.A01;
    }

    public static final boolean A04(C37465HrF c37465HrF) {
        if (!A06(c37465HrF)) {
            return false;
        }
        Integer numA00 = AbstractC41152Jd1.A00(c37465HrF.A09);
        return numA00 == C0RG.A02 || numA00 == C0RG.A15 || numA00 == C0RG.A1G || numA00 == C0RG.A1O || numA00 == C0RG.A03 || numA00 == C0RG.A04 || numA00 == C0RG.A05 || numA00 == C0RG.A07 || numA00 == C0RG.A08 || numA00 == C0RG.A0B;
    }

    public static final boolean A05(C37465HrF c37465HrF) {
        return A06(c37465HrF) && AbstractC41152Jd1.A00(c37465HrF.A09) == C0RG.A0E;
    }

    public static final boolean A06(C37465HrF c37465HrF) {
        EnumC39908Iwr enumC39908Iwr = c37465HrF.A07;
        return enumC39908Iwr == EnumC39908Iwr.A0B || enumC39908Iwr == EnumC39908Iwr.A0D || enumC39908Iwr == EnumC39908Iwr.A0C;
    }

    public static final boolean A07(C37465HrF c37465HrF) {
        return (A03(c37465HrF) || A04(c37465HrF) || A05(c37465HrF)) && C42031JuB.A00.A09(c37465HrF.A02);
    }

    public final long A08() {
        int iOrdinal = this.A07.ordinal();
        return Double.doubleToRawLongBits(iOrdinal != 9 ? (iOrdinal == 12 || iOrdinal == 10) ? 233.0d : iOrdinal != 11 ? iOrdinal != 1 ? iOrdinal != 8 ? 144.0d : 172.0d : 90.0d : 132.0d : 300.0d);
    }

    public final long A09() {
        double d;
        int iOrdinal = this.A07.ordinal();
        if (iOrdinal == 9 || iOrdinal == 12 || iOrdinal == 10) {
            d = 300.0d;
        } else if (iOrdinal == 11) {
            d = 132.0d;
        } else if (iOrdinal != 8) {
            switch (iOrdinal) {
                case 1:
                    d = 90.0d;
                    break;
                case 2:
                case 3:
                    d = 196.0d;
                    break;
                default:
                    d = 144.0d;
                    break;
            }
        } else {
            d = 200.0d;
        }
        return Double.doubleToRawLongBits(d);
    }

    public final EnumC40032Iyw A0A() {
        int iOrdinal = this.A07.ordinal();
        if (iOrdinal != 9) {
            if (iOrdinal == 11) {
                return EnumC40032Iyw.A04;
            }
            if (iOrdinal != 1) {
                return iOrdinal != 8 ? EnumC40032Iyw.A2E : EnumC40032Iyw.A1W;
            }
        }
        return EnumC40032Iyw.A1N;
    }

    public final String A0B() {
        Application application;
        int i;
        int iOrdinal = this.A07.ordinal();
        if (iOrdinal == 9) {
            application = this.A00;
            i = 2132026827;
        } else if (iOrdinal == 12) {
            application = this.A00;
            i = 2132026792;
        } else {
            if (iOrdinal == 10) {
                C24750yX.A0G(this.A02, 0);
                return "";
            }
            if (iOrdinal == 11) {
                application = this.A00;
                i = 2132019219;
            } else if (iOrdinal != 1) {
                application = this.A00;
                i = 2132026600;
                if (iOrdinal != 8) {
                    i = 2132026856;
                }
            } else {
                application = this.A00;
                i = 2132026624;
            }
        }
        return C18N.A0t(application, i);
    }

    public final void A0C() {
        C41803Jns c41803Jns = this.A04;
        EnumC56836SXz enumC56836SXzA01 = A01(this);
        String str = this.A0A;
        EnumC40067Izh enumC40067IzhA00 = A00(this);
        AbstractC93754aD.A1K(enumC56836SXzA01, enumC40067IzhA00);
        C41803Jns.A01(enumC40067IzhA00, enumC56836SXzA01, c41803Jns, "meta_ai_nux_close_skip", str, null, C05A.A0E());
    }

    public final void A0D() {
        C41803Jns c41803Jns = this.A04;
        EnumC56836SXz enumC56836SXzA01 = A01(this);
        String str = this.A0A;
        EnumC40067Izh enumC40067IzhA00 = A00(this);
        AbstractC93754aD.A1K(enumC56836SXzA01, enumC40067IzhA00);
        C41803Jns.A01(enumC40067IzhA00, enumC56836SXzA01, c41803Jns, "meta_ai_nux_impression", str, null, C05A.A0E());
    }

    public final void A0E() {
        C41803Jns c41803Jns = this.A04;
        EnumC56836SXz enumC56836SXzA01 = A01(this);
        String str = this.A0A;
        EnumC40067Izh enumC40067IzhA00 = A00(this);
        AbstractC93754aD.A1K(enumC56836SXzA01, enumC40067IzhA00);
        C41803Jns.A01(enumC40067IzhA00, enumC56836SXzA01, c41803Jns, "meta_ai_nux_not_now_clicked", str, null, C05A.A0E());
        C0WC c0wc = this.A0B;
        C41903JrO.A00(C39677It5.A00, (C41903JrO) c0wc.getValue(), c0wc);
        this.A0G = false;
    }

    public final void A0F() {
        C4D0 viewModelScope;
        int i;
        MetaAINuxRepository metaAINuxRepository = this.A06;
        EnumC39908Iwr enumC39908Iwr = this.A07;
        C24750yX.A0G(enumC39908Iwr, 0);
        if (MetaAINuxRepository.A00(metaAINuxRepository).getBoolean(MetaAINuxRepository.A02(enumC39908Iwr), false)) {
            C0WC c0wc = this.A0B;
            C41903JrO c41903JrO = (C41903JrO) c0wc.getValue();
            C39674It2 c39674It2 = new C39674It2();
            c39674It2.A00 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C41903JrO.A00(c39674It2, c41903JrO, c0wc);
            return;
        }
        if (this.A0I) {
            viewModelScope = ViewModelKt.getViewModelScope(this);
            i = 23;
        } else {
            A0D();
            C0WC c0wc2 = this.A0B;
            C41903JrO.A00(C39675It3.A00, (C41903JrO) c0wc2.getValue(), c0wc2);
            if (this.A0E) {
                return;
            }
            viewModelScope = ViewModelKt.getViewModelScope(this);
            i = 25;
        }
        C43329KdW.A02(this, viewModelScope, i);
    }

    public final void A0G(boolean z) {
        this.A0D = z;
        if (z) {
            C41803Jns c41803Jns = this.A04;
            EnumC56836SXz enumC56836SXzA01 = A01(this);
            String str = this.A0A;
            EnumC40067Izh enumC40067IzhA00 = A00(this);
            AbstractC93754aD.A1K(enumC56836SXzA01, enumC40067IzhA00);
            C41803Jns.A01(enumC40067IzhA00, enumC56836SXzA01, c41803Jns, "meta_ai_nux_action", str, null, C05A.A0E());
            if (this.A0E) {
                C43329KdW.A02(this, ViewModelKt.getViewModelScope(this), 24);
            }
        }
        C0WC c0wc = this.A0B;
        C41903JrO c41903JrO = (C41903JrO) c0wc.getValue();
        C39674It2 c39674It2 = new C39674It2();
        c39674It2.A00 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C41903JrO.A00(c39674It2, c41903JrO, c0wc);
    }
}
