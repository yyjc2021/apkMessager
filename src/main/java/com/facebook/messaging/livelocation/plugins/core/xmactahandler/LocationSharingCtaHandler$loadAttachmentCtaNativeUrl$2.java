package com.facebook.messaging.livelocation.plugins.core.xmactahandler;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.C0AV;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C140186hC;
import p000X.C187208rO;
import p000X.C273418w;
import p000X.C42811uK;
import p000X.C48272Au;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.livelocation.plugins.core.xmactahandler.LocationSharingCtaHandler$loadAttachmentCtaNativeUrl$2", m489f = "LocationSharingCtaHandler.kt", i = {}, m490l = {124}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class LocationSharingCtaHandler$loadAttachmentCtaNativeUrl$2 extends C0NU implements Function2 {
    public final /* synthetic */ int $ctaId;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public int I$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ LocationSharingCtaHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationSharingCtaHandler$loadAttachmentCtaNativeUrl$2(FbUserSession fbUserSession, LocationSharingCtaHandler locationSharingCtaHandler, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.$fbUserSession = fbUserSession;
        this.$ctaId = i;
        this.this$0 = locationSharingCtaHandler;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new LocationSharingCtaHandler$loadAttachmentCtaNativeUrl$2(this.$fbUserSession, this.this$0, interfaceC09350Kg, this.$ctaId);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((LocationSharingCtaHandler$loadAttachmentCtaNativeUrl$2) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            return obj;
        }
        C0AX.A01(obj);
        FbUserSession fbUserSession = this.$fbUserSession;
        int i2 = this.$ctaId;
        LocationSharingCtaHandler locationSharingCtaHandler = this.this$0;
        this.L$0 = fbUserSession;
        this.L$1 = locationSharingCtaHandler;
        this.I$0 = i2;
        this.label = 1;
        String str = C42811uK.__redex_internal_original_name;
        C42811uK c42811uK = new C42811uK(1, C0AV.A02(this));
        c42811uK.A0G();
        ((C140186hC) AbstractC29061Hl.A06(fbUserSession, 66927)).A00(new C187208rO(c42811uK, 7), ((C48272Au) C273418w.A0D(locationSharingCtaHandler.A01)).A00("1645341882290020"), i2);
        Object objA0F = c42811uK.A0F();
        return objA0F == c0ay ? c0ay : objA0F;
    }
}
