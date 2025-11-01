package com.facebook.messaging.communitymessaging.plugins.channellist.createorsuggestchatentrypointitemsupplier;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC29061Hl;
import p000X.AbstractC35771gZ;
import p000X.C0RG;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C35611gH;
import p000X.C35641gK;
import p000X.C52712Wn;
import p000X.C56255Rz7;
import p000X.SIR;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class CreateOrSuggestChatEntryPointItemSupplierImplementation {
    public LiveData A00;
    public LiveData A01;
    public boolean A02;
    public final Observer A03;
    public final Observer A04;
    public final FbUserSession A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C35611gH A08;
    public final C35641gK A09;
    public final Context A0A;

    public CreateOrSuggestChatEntryPointItemSupplierImplementation(Context context, FbUserSession fbUserSession, C35611gH c35611gH, C35641gK c35641gK) {
        C18P.A1J(context, c35611gH);
        this.A0A = context;
        this.A09 = c35641gK;
        this.A08 = c35611gH;
        this.A05 = fbUserSession;
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 100309);
        this.A06 = C273518x.A00(82456);
        this.A03 = new C56255Rz7(this, 11);
        this.A04 = new C56255Rz7(this, 12);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ImmutableList A00() throws NumberFormatException {
        ImmutableList immutableListM410of;
        Community community;
        String str;
        LiveData liveData = this.A01;
        if (liveData == null || (community = (Community) liveData.getValue()) == null) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            C52712Wn c52712Wn = (C52712Wn) AbstractC29061Hl.A06(this.A05, 67855);
            String str2 = community.A0U;
            C24750yX.A0C(str2);
            boolean zA00 = c52712Wn.A00(0, Long.parseLong(str2));
            C35641gK c35641gK = this.A09;
            ThreadKey threadKey = c35641gK.A02;
            if (threadKey != null && (str = c35641gK.A05) != null) {
                Integer numA05 = community.A05();
                C24750yX.A0C(numA05);
                Integer num = C0RG.A01;
                if (numA05 != num && this.A02) {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    long jA0w = threadKey.A0w();
                    long j = Long.parseLong(str);
                    StaticUnitConfig staticUnitConfig = new StaticUnitConfig(num, "1553637598292592", AbstractC35771gZ.A00("1553637598292592"), false);
                    SIR sir = new SIR(null, staticUnitConfig);
                    sir.A00 = jA0w;
                    sir.A01 = j;
                    sir.A03 = zA00;
                    sir.A02 = staticUnitConfig;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add((Object) sir);
                    immutableListM410of = builder.build();
                }
            }
        }
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }
}
