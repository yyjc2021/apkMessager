package com.facebook.messaging.communitymessaging.plugins.channelimageediting.defaultemojigradient;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.channelimageediting.model.EmojiGradientModel;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C22937Au9;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C37991kY;

/* loaded from: classes11.dex */
public final class DefaultEmojiGradientProviderImplementation {
    public static final List A03 = AbstractC16250gj.A1H("FFCCCFFE", "FFCCFBF7");
    public FbUserSession A00;
    public C37991kY A01;
    public C273418w A02;

    public static final EmojiGradientModel A00(DefaultEmojiGradientProviderImplementation defaultEmojiGradientProviderImplementation) {
        try {
            Object objA0S = defaultEmojiGradientProviderImplementation.A01.A0S(C18O.A0k(C22937Au9.A00(defaultEmojiGradientProviderImplementation.A02.A00), 36879050221355953L), EmojiGradientModel.class);
            C24750yX.A0C(objA0S);
            return (EmojiGradientModel) objA0S;
        } catch (Exception e) {
            C18960nH.A0H("DefaultEmojiGradientProviderImplementation", "Failed to parse default emoji gradient from MC", e);
            return new EmojiGradientModel("\u1f4ac", A03);
        }
    }
}
