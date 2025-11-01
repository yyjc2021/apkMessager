package com.facebook.messaging.nativepagereply.contactstab.data;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import p000X.C06D;
import p000X.C1279360w;
import p000X.C152567Br;
import p000X.C1CL;
import p000X.C4XT;
import p000X.C64352vo;
import p000X.ECK;
import p000X.EnumC680238d;
import p000X.FEc;
import p000X.InterfaceC164817mo;

/* loaded from: classes7.dex */
public final class PageContactsDataFetch extends C4XT {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public FbUserSession A01;
    public FEc A02;
    public C1279360w A03;

    public static PageContactsDataFetch create(C1279360w c1279360w, FEc fEc) {
        PageContactsDataFetch pageContactsDataFetch = new PageContactsDataFetch();
        pageContactsDataFetch.A03 = c1279360w;
        pageContactsDataFetch.A00 = fEc.A00;
        pageContactsDataFetch.A01 = fEc.A01;
        pageContactsDataFetch.A02 = fEc;
        return pageContactsDataFetch;
    }

    @Override // p000X.C4XT
    public InterfaceC164817mo A01() {
        C1279360w c1279360w = this.A03;
        int i = this.A00;
        FbUserSession fbUserSession = this.A01;
        C06D.A02(fbUserSession);
        C06D.A04(C1CL.A02(fbUserSession).mIsPageContext);
        C64352vo c64352voA00 = C64352vo.A00(68);
        c64352voA00.A08("id", ((FbUserSessionImpl) fbUserSession).A02);
        c64352voA00.A07("time_window", 2592000L);
        c64352voA00.A09("limit", i);
        c64352voA00.A09("latest_messenger_threads_connection_first", 25);
        C152567Br c152567Br = new C152567Br(c64352voA00, null);
        c152567Br.A04 = C1CL.A02(fbUserSession);
        return ECK.A0h(c1279360w, c152567Br, 367103207806489L);
    }
}
