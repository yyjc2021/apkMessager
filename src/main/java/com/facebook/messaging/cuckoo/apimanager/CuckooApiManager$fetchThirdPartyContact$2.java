package com.facebook.messaging.cuckoo.apimanager;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C24750yX;
import p000X.C2C2;
import p000X.C4AO;
import p000X.C5RU;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.cuckoo.apimanager.CuckooApiManager$fetchThirdPartyContact$2", m489f = "CuckooApiManager.kt", i = {}, m490l = {271}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class CuckooApiManager$fetchThirdPartyContact$2 extends C0NU implements Function2 {
    public final /* synthetic */ int $appId;
    public final /* synthetic */ boolean $shouldCreateContact;
    public final /* synthetic */ String $username;
    public int label;
    public final /* synthetic */ CuckooApiManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CuckooApiManager$fetchThirdPartyContact$2(CuckooApiManager cuckooApiManager, String str, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z) {
        super(2, interfaceC09350Kg);
        this.this$0 = cuckooApiManager;
        this.$shouldCreateContact = z;
        this.$username = str;
        this.$appId = i;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new CuckooApiManager$fetchThirdPartyContact$2(this.this$0, this.$username, interfaceC09350Kg, this.$appId, this.$shouldCreateContact);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((CuckooApiManager$fetchThirdPartyContact$2) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        String str;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        boolean z = true;
        if (i == 0) {
            C0AX.A01(obj);
            CuckooApiManager.A01("fetch_third_party_contact", null, null);
            C4AO c4ao = CuckooApiManager.A00(this.this$0).A03(this.$shouldCreateContact ? AbstractC22352AkD.A0k(2) : null, this.$username, this.$appId).A01;
            C24750yX.A0C(c4ao);
            this.label = 1;
            obj = C2C2.A00(c4ao, this);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        C5RU c5ru = (C5RU) obj;
        if (c5ru.A00 == 0) {
            str = "fetch_third_party_contact_success";
        } else {
            z = false;
            str = "fetch_third_party_contact_failure";
        }
        CuckooApiManager.A01(str, c5ru.A01, c5ru.A02);
        return Boolean.valueOf(z);
    }
}
