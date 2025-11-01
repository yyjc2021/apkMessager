package com.facebook.omnistore.module;

import com.facebook.omnistore.mqtt.FacebookOmnistoreMqtt;
import p000X.C272118f;
import p000X.C45U;
import p000X.C58662k3;
import p000X.C58782kV;

/* loaded from: classes2.dex */
public class DefaultOmnistoreOpener implements OmnistoreOpener {
    public final FacebookOmnistoreMqtt mFacebookOmnistoreMqtt = (FacebookOmnistoreMqtt) C272118f.A01(66616);
    public final C58662k3 mOmnistoreFactory = (C58662k3) C272118f.A01(16845);

    /* renamed from: _UL__ULSEP_com_facebook_omnistore_module_DefaultOmnistoreOpener_ULSEP_FACTORY_METHOD */
    public static final DefaultOmnistoreOpener m305x76433c00(int i, C45U c45u, Object obj) {
        return new DefaultOmnistoreOpener();
    }

    @Override // com.facebook.omnistore.module.OmnistoreOpener
    public void deleteOmnistore() {
        this.mOmnistoreFactory.A00.A01();
    }

    @Override // com.facebook.omnistore.module.OmnistoreOpener
    public C58782kV openOmnistoreInstance() {
        return this.mOmnistoreFactory.A00(this.mFacebookOmnistoreMqtt.getProtocolProvider());
    }
}
