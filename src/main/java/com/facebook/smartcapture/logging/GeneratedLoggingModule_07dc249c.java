package com.facebook.smartcapture.logging;

import p000X.AbstractC878046y;
import p000X.AbstractC93764aE;
import p000X.C1Ae;
import p000X.C41788JnZ;
import p000X.C45U;
import p000X.M1J;
import p000X.MPS;
import p000X.O03;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class GeneratedLoggingModule_07dc249c extends AbstractC878046y {
    /* renamed from: _UL__ULSEP_com_facebook_smartcapture_experimentation_SessionlessExperimentConfig_ULSEP_FACTORY_METHOD */
    public static final O03 m319x146aa5db(int i, C45U c45u, Object obj) {
        return new O03();
    }

    /* renamed from: _UL__ULSEP_com_facebook_smartcapture_federatedanalytics_PapayaUtil_ULSEP_FACTORY_METHOD */
    public static final MPS m320x29fc6639(int i, C45U c45u, Object obj) {
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        MPS mps = new MPS();
        mps.A00 = c1AeA0D;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mps;
    }

    /* renamed from: _UL__ULSEP_com_facebook_smartcapture_logging_CardDataLogger_ULSEP_FACTORY_METHOD */
    public static final CardDataLogger m321x4d0ae6ce(int i, C45U c45u, Object obj) {
        return new CardDataLogger(AbstractC93764aE.A0D(c45u));
    }

    /* renamed from: _UL__ULSEP_com_facebook_smartcapture_logging_DefaultSmartCaptureLogger_ULSEP_FACTORY_METHOD */
    public static final DefaultSmartCaptureLogger m322xf18dbc54(int i, C45U c45u, Object obj) {
        return new DefaultSmartCaptureLogger(AbstractC93764aE.A0D(c45u));
    }

    /* renamed from: _UL__ULSEP_com_facebook_smartcapture_logging_SmartCaptureQpl_ULSEP_FACTORY_METHOD */
    public static final SmartCaptureQpl m323x7e201172(int i, C45U c45u, Object obj) {
        return new SmartCaptureQpl();
    }

    /* renamed from: _UL__ULSEP_com_facebook_smartcapture_resources_DefaultDrawableProvider_ULSEP_FACTORY_METHOD */
    public static final C41788JnZ m324xddb4c4cc(int i, C45U c45u, Object obj) {
        return new C41788JnZ(AbstractC93764aE.A0D(c45u));
    }

    /* renamed from: _UL__ULSEP_com_facebook_smartcapture_resources_XMDSDrawableProvider_ULSEP_FACTORY_METHOD */
    public static final M1J m325x21f630cb(int i, C45U c45u, Object obj) {
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        M1J m1j = new M1J(c1AeA0D);
        m1j.A00 = c1AeA0D;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return m1j;
    }
}
