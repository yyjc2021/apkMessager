package p000X;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.shared.nux.data.MetaAINuxRepository;
import redex.C$StoreFenceHelper;

/* renamed from: X.K2v, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42316K2v implements ViewModelProvider.Factory {
    public final Application A00;
    public final Bundle A01;
    public final AnonymousClass473 A02;
    public final C41782JnS A03;
    public final MetaAILoggingParams A04;
    public final EnumC39908Iwr A05;
    public final Integer A06;
    public final String A07;
    public final String A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;

    public C42316K2v(Application application, Bundle bundle, AnonymousClass473 anonymousClass473, C41782JnS c41782JnS, MetaAILoggingParams metaAILoggingParams, EnumC39908Iwr enumC39908Iwr, Integer num, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        AbstractC93764aE.A0k(1, application, enumC39908Iwr, str);
        AbstractC93744aC.A1L(c41782JnS, 7, num);
        C24750yX.A0G(bundle, 13);
        this.A00 = application;
        this.A02 = anonymousClass473;
        this.A05 = enumC39908Iwr;
        this.A07 = str;
        this.A08 = str2;
        this.A04 = metaAILoggingParams;
        this.A03 = c41782JnS;
        this.A0C = z;
        this.A0B = z2;
        this.A06 = num;
        this.A0A = z3;
        this.A09 = z4;
        this.A01 = bundle;
        this.A0D = z5;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        Application application = this.A00;
        AnonymousClass473 anonymousClass473 = this.A02;
        EnumC39908Iwr enumC39908Iwr = this.A05;
        String str = this.A07;
        String str2 = this.A08;
        MetaAILoggingParams metaAILoggingParams = this.A04;
        C41782JnS c41782JnS = this.A03;
        boolean z = this.A0C;
        boolean z2 = this.A0B;
        boolean z3 = this.A0A;
        Integer num = this.A06;
        boolean z4 = this.A09;
        Bundle bundle = this.A01;
        boolean z5 = this.A0D;
        C41803Jns c41803JnsA00 = JHN.A00(anonymousClass473, metaAILoggingParams);
        MetaAINuxRepository metaAINuxRepository = new MetaAINuxRepository(application, anonymousClass473);
        AbstractC165617oR.A1X(bundle, 13, c41803JnsA00);
        C37465HrF c37465HrF = new C37465HrF();
        c37465HrF.A00 = application;
        c37465HrF.A02 = anonymousClass473;
        c37465HrF.A07 = enumC39908Iwr;
        c37465HrF.A09 = str;
        c37465HrF.A0A = str2;
        c37465HrF.A05 = metaAILoggingParams;
        c37465HrF.A03 = c41782JnS;
        c37465HrF.A0I = z;
        c37465HrF.A0H = z2;
        c37465HrF.A0F = z3;
        c37465HrF.A08 = num;
        c37465HrF.A0E = z4;
        c37465HrF.A01 = bundle;
        c37465HrF.A0J = z5;
        c37465HrF.A04 = c41803JnsA00;
        c37465HrF.A06 = metaAINuxRepository;
        C39676It4 c39676It4 = C39676It4.A00;
        C41903JrO c41903JrO = new C41903JrO();
        c41903JrO.A00 = c39676It4;
        c41903JrO.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C0VW c0vwA10 = AbstractC22352AkD.A10(c41903JrO);
        c37465HrF.A0B = c0vwA10;
        c37465HrF.A0C = c0vwA10;
        c37465HrF.A0G = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37465HrF;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }
}
