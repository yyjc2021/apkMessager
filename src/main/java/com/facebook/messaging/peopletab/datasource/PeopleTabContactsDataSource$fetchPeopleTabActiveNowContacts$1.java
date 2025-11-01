package com.facebook.messaging.peopletab.datasource;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.tigon.tigonhuc.HucClient;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22357AkI;
import p000X.AbstractC85313yE;
import p000X.AbstractC91064Mx;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.BI9;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C1O9;
import p000X.C26963CmR;
import p000X.C273418w;
import p000X.C28014DIl;
import p000X.C28018DIp;
import p000X.C29412DsD;
import p000X.C4KY;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.peopletab.datasource.PeopleTabContactsDataSource$fetchPeopleTabActiveNowContacts$1", m489f = "PeopleTabContactsDataSource.kt", i = {}, m490l = {HucClient.BODY_UPLOAD_TIMEOUT_SECONDS}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PeopleTabContactsDataSource$fetchPeopleTabActiveNowContacts$1 extends C0NU implements Function2 {
    public final /* synthetic */ String $after;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ int $first;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C26963CmR this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeopleTabContactsDataSource$fetchPeopleTabActiveNowContacts$1(Context context, FbUserSession fbUserSession, C26963CmR c26963CmR, String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.$first = i;
        this.$after = str;
        this.this$0 = c26963CmR;
        this.$fbUserSession = fbUserSession;
        this.$context = context;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i = this.$first;
        String str = this.$after;
        C26963CmR c26963CmR = this.this$0;
        PeopleTabContactsDataSource$fetchPeopleTabActiveNowContacts$1 peopleTabContactsDataSource$fetchPeopleTabActiveNowContacts$1 = new PeopleTabContactsDataSource$fetchPeopleTabActiveNowContacts$1(this.$context, this.$fbUserSession, c26963CmR, str, interfaceC09350Kg, i);
        peopleTabContactsDataSource$fetchPeopleTabActiveNowContacts$1.L$0 = obj;
        return peopleTabContactsDataSource$fetchPeopleTabActiveNowContacts$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((PeopleTabContactsDataSource$fetchPeopleTabActiveNowContacts$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            C4KY c4ky = (C4KY) this.L$0;
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            AbstractC22357AkI.A1B(graphQlQueryParamSetA0U, this.$first);
            graphQlQueryParamSetA0U.A06("after", this.$after);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BI9.class, null, "FetchPeopleTabActiveNowContacts", null, "fbandroid", null, -104128005, 0, 2687595471L, 2687595471L, false, true));
            C273418w.A0G(this.this$0.A00);
            ((AbstractC91064Mx) c84793wtA0F).A03 = C18N.A1X(AbstractC93734aB.A0o(this.$fbUserSession, 0), 72342595184436138L) ? C18N.A0B(C1CO.A03(), 72624070160483896L) : 0L;
            C1O9.A02(this.$fbUserSession).ASb(new C28014DIl(c4ky, 18), new C28018DIp(c4ky, 17), c84793wtA0F);
            C29412DsD c29412DsD = C29412DsD.A00;
            this.label = 1;
            if (AbstractC85313yE.A00(this, c29412DsD, c4ky) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}
