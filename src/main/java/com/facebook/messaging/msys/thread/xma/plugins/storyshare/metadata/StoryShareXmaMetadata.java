package com.facebook.messaging.msys.thread.xma.plugins.storyshare.metadata;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC93764aE;
import p000X.C0CS;
import p000X.C17700kr;
import p000X.C186228pe;
import p000X.C18N;
import p000X.C1CO;
import p000X.C69H;
import p000X.C6DJ;
import p000X.C6FQ;
import p000X.C6FS;
import p000X.C7JX;
import p000X.ECS;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class StoryShareXmaMetadata {
    public final Context A00;
    public final C6DJ A01;
    public final FbUserSession A02;

    @NeverInline
    public StoryShareXmaMetadata(Context context, FbUserSession fbUserSession, C6DJ c6dj) {
        AbstractC93764aE.A0k(1, c6dj, context, fbUserSession);
        this.A01 = c6dj;
        this.A00 = context;
        this.A02 = fbUserSession;
    }

    public final void A00(C6FQ c6fq) {
        int iA00;
        C69H c69h;
        if (!C18N.A1X(C1CO.A08(), 36315739500062939L)) {
            String strAjB = this.A01.AjB();
            if (strAjB == null) {
                strAjB = "";
            }
            C6FS c6fs = C6FS.A1E;
            C7JX c7jx = new C7JX();
            c7jx.A01 = strAjB;
            c7jx.A00 = c6fs;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6fq.A04 = c7jx;
            c6fq.A05(C17700kr.A00);
            c6fq.A01 = null;
            return;
        }
        c6fq.A0E = "";
        c6fq.A0D = "";
        Object obj = this.A01;
        Integer nullableInteger = ((ECS) obj).mResultSet.getNullableInteger(0, 178);
        if (nullableInteger == null || 1 != nullableInteger.intValue()) {
            iA00 = ((ECS) obj).mResultSet.getNullableInteger(0, 33) != null ? C0CS.A00(this.A00, r0.intValue()) : this.A00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19002a);
            c69h = C69H.A00;
        } else {
            c69h = C69H.A00;
            iA00 = C0CS.A00(this.A00, C18N.A1X(C1CO.A03(), 2378184921496887207L) ? 144.0f : 2.0f);
        }
        c6fq.A01(c69h, new C186228pe(iA00, 2));
    }
}
