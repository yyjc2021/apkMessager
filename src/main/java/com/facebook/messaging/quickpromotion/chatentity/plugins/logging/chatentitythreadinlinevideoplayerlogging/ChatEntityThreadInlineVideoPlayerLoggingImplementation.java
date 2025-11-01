package com.facebook.messaging.quickpromotion.chatentity.plugins.logging.chatentitythreadinlinevideoplayerlogging;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.TraceFieldType;
import p000X.AbstractC165637oT;
import p000X.AbstractC44809L6o;
import p000X.AbstractC93754aD;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C62112rg;
import p000X.MKB;

/* loaded from: classes8.dex */
public final class ChatEntityThreadInlineVideoPlayerLoggingImplementation {
    public FbUserSession A00;
    public ThreadKey A01;
    public String A02;
    public String A03;

    public static final void A00(ChatEntityThreadInlineVideoPlayerLoggingImplementation chatEntityThreadInlineVideoPlayerLoggingImplementation, String str) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), AbstractC44809L6o.A00(103));
        if (c62112rgA0A.isSampled()) {
            String str2 = chatEntityThreadInlineVideoPlayerLoggingImplementation.A02;
            if (str2 == null) {
                str2 = "-1";
            }
            c62112rgA0A.A7f("entity_id", str2);
            c62112rgA0A.A5q(MKB.SINGLETON_QUICK_PROMOTION, C18M.A00(44));
            c62112rgA0A.A0J(AbstractC44809L6o.A00(561));
            AbstractC165637oT.A19(c62112rgA0A, chatEntityThreadInlineVideoPlayerLoggingImplementation.A01);
            c62112rgA0A.A6Z("extra", AbstractC93754aD.A0y("video_action", str, C18N.A17(TraceFieldType.VideoId, chatEntityThreadInlineVideoPlayerLoggingImplementation.A03)));
            c62112rgA0A.Beo();
        }
    }
}
