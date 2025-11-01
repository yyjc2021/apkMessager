package com.facebook.messaging.communitymessaging.plugins.channellist.channellistitemsupplier;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;
import p000X.AbstractC22363AkO;
import p000X.AbstractC29061Hl;
import p000X.C18N;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C30392ELa;
import p000X.C34240GEj;
import p000X.C35611gH;
import p000X.C35641gK;
import p000X.C56255Rz7;
import p000X.EnumC37081iu;

/* loaded from: classes11.dex */
public final class ChannelListItemSupplierImplementation {
    public LiveData A00;
    public LiveData A01;
    public EnumC37081iu A02;
    public List A03;
    public final Context A04;
    public final Observer A05;
    public final Observer A06;
    public final FbUserSession A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C35611gH A0C;
    public final C35641gK A0D;
    public final ThreadKey A0E;

    public ChannelListItemSupplierImplementation(Context context, FbUserSession fbUserSession, C35611gH c35611gH, C35641gK c35641gK) {
        String str;
        AbstractC22363AkO.A1U(c35641gK, fbUserSession, c35611gH, context);
        this.A0D = c35641gK;
        this.A07 = fbUserSession;
        this.A0C = c35611gH;
        this.A04 = context;
        this.A03 = C18N.A0c();
        this.A02 = EnumC37081iu.A05;
        ThreadKey threadKey = c35641gK.A02;
        this.A0E = threadKey;
        this.A0A = AbstractC29061Hl.A02(fbUserSession, 100309);
        this.A0B = C273318u.A00(82775);
        C273418w c273418wA00 = C273518x.A00(82456);
        this.A09 = c273418wA00;
        this.A08 = C273318u.A00(82774);
        this.A05 = new C56255Rz7(this, 9);
        this.A06 = new C56255Rz7(this, 10);
        if (threadKey == null || (str = c35641gK.A05) == null) {
            return;
        }
        C273418w.A0G(c273418wA00);
        this.A00 = C34240GEj.A00(fbUserSession, null, threadKey, str, false, false);
        this.A01 = ((C30392ELa) C273418w.A0D(this.A0A)).A01(threadKey);
    }
}
