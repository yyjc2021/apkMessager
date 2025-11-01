package com.facebook.messaging.peopletab.datasource;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC165597oP;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22357AkI;
import p000X.AbstractC85313yE;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.BIG;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C18O;
import p000X.C1O9;
import p000X.C24750yX;
import p000X.C28014DIl;
import p000X.C28018DIp;
import p000X.C29413DsE;
import p000X.C4KY;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.CLL;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.peopletab.datasource.PeopleTabContactsDataSource$fetchPeopleTabContacts$1", m489f = "PeopleTabContactsDataSource.kt", i = {}, m490l = {81}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PeopleTabContactsDataSource$fetchPeopleTabContacts$1 extends C0NU implements Function2 {
    public final /* synthetic */ String $after;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ CLL $filterSegment;
    public final /* synthetic */ int $first;
    public final /* synthetic */ ImmutableList $orderby;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeopleTabContactsDataSource$fetchPeopleTabContacts$1(Context context, FbUserSession fbUserSession, CLL cll, ImmutableList immutableList, String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.$first = i;
        this.$after = str;
        this.$orderby = immutableList;
        this.$filterSegment = cll;
        this.$fbUserSession = fbUserSession;
        this.$context = context;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i = this.$first;
        String str = this.$after;
        ImmutableList immutableList = this.$orderby;
        CLL cll = this.$filterSegment;
        PeopleTabContactsDataSource$fetchPeopleTabContacts$1 peopleTabContactsDataSource$fetchPeopleTabContacts$1 = new PeopleTabContactsDataSource$fetchPeopleTabContacts$1(this.$context, this.$fbUserSession, cll, immutableList, str, interfaceC09350Kg, i);
        peopleTabContactsDataSource$fetchPeopleTabContacts$1.L$0 = obj;
        return peopleTabContactsDataSource$fetchPeopleTabContacts$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((PeopleTabContactsDataSource$fetchPeopleTabContacts$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x008b A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str;
        C29413DsE c29413DsE;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            C4KY c4ky = (C4KY) this.L$0;
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            AbstractC22357AkI.A1B(graphQlQueryParamSetA0U, this.$first);
            graphQlQueryParamSetA0U.A06("after", this.$after);
            graphQlQueryParamSetA0U.A07("orderby", this.$orderby);
            CLL cll = this.$filterSegment;
            if (cll == CLL.A04) {
                graphQlQueryParamSetA0U.A03("with_current_city");
                str = "CURRENT_CITY";
            } else if (cll == CLL.A07) {
                graphQlQueryParamSetA0U.A03("with_mutual_education");
                str = "EDUCATION";
            } else if (cll == CLL.A06) {
                graphQlQueryParamSetA0U.A03("with_hometown");
                str = "HOMETOWN";
            } else {
                if (cll == CLL.A08) {
                    graphQlQueryParamSetA0U.A03("with_mutual_company");
                    str = "WORK";
                }
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BIG.class, null, "FetchPeopleTabAllContacts", null, "fbandroid", null, 653498835, 0, 2441011836L, 2441011836L, false, true));
                C1O9.A02(this.$fbUserSession).ASb(new C28014DIl(c4ky, 19), new C28018DIp(c4ky, 18), c84793wtA0F);
                c29413DsE = C29413DsE.A00;
                this.label = 1;
                if (AbstractC85313yE.A00(this, c29413DsE, c4ky) == c0ay) {
                    return c0ay;
                }
            }
            graphQlQueryParamSetA0U.A07(AbstractC165597oP.A00(503), C24750yX.A07(str));
            C84793wt c84793wtA0F2 = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BIG.class, null, "FetchPeopleTabAllContacts", null, "fbandroid", null, 653498835, 0, 2441011836L, 2441011836L, false, true));
            C1O9.A02(this.$fbUserSession).ASb(new C28014DIl(c4ky, 19), new C28018DIp(c4ky, 18), c84793wtA0F2);
            c29413DsE = C29413DsE.A00;
            this.label = 1;
            if (AbstractC85313yE.A00(this, c29413DsE, c4ky) == c0ay) {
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
