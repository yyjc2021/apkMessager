package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.LinkShareIntentModel;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Gt1, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35480Gt1 implements HQH {
    public Context A00;
    public FbUserSession A01;
    public A6P A02;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0032 A[PHI: r5
      0x0032: PHI (r5v3 java.lang.String) = (r5v1 java.lang.String), (r5v0 java.lang.String) binds: [B:30:0x006f, B:10:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0072 A[PHI: r5
      0x0072: PHI (r5v2 java.lang.String) = (r5v1 java.lang.String), (r5v3 java.lang.String), (r5v3 java.lang.String), (r5v3 java.lang.String) binds: [B:30:0x006f, B:12:0x0036, B:14:0x003b, B:16:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.HQH
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList AL8(ThreadKey threadKey, LinkShareIntentModel linkShareIntentModel, String str) {
        String strA01;
        boolean zA0Q = C24750yX.A0Q(0, threadKey, linkShareIntentModel);
        ImmutableList.Builder builder = ImmutableList.builder();
        boolean z = linkShareIntentModel.A01.isExternalShareSource;
        FbUserSession fbUserSession = this.A01;
        String str2 = linkShareIntentModel.A02;
        if (!z || str2 == null || str2.length() == 0 || AbstractC18130li.A08(str2, linkShareIntentModel.A04, 0, false) < 0 || !C18N.A1X(C1CO.A03(), 72339915123789379L)) {
            str2 = linkShareIntentModel.A04;
            if (z) {
                if (threadKey.A15()) {
                    C24750yX.A0G(str2, 0);
                    if (str == null || str.length() == 0) {
                        strA01 = A01(str2, str);
                    } else {
                        String strA0x = AbstractC10760Rg.A0x("mp:", str, "ms:", str2);
                        C24750yX.A0C(strA0x);
                        int length = strA0x.length() - (zA0Q ? 1 : 0);
                        int i = 0;
                        boolean z2 = false;
                        while (i <= length) {
                            int i2 = length;
                            if (!z2) {
                                i2 = i;
                            }
                            boolean zA1K = AbstractC93764aE.A1K(strA0x, i2);
                            if (z2) {
                                if (!zA1K) {
                                    break;
                                }
                                length--;
                            } else if (zA1K) {
                                i++;
                            } else {
                                z2 = true;
                            }
                        }
                        strA01 = AbstractC93754aD.A0o(length, i, strA0x);
                    }
                }
            }
        }
        A6P a6p = this.A02;
        builder.add((Object) a6p.A0J(fbUserSession, threadKey, strA01));
        String str3 = linkShareIntentModel.A02;
        if (str3 != null) {
            builder.add((Object) a6p.A0J(fbUserSession, threadKey, str3));
        }
        return C1C4.A01(builder);
    }

    public static final String A01(String str, String str2) {
        C24750yX.A0G(str, 0);
        if (str2 == null) {
            str2 = "";
        }
        String strA0b = AbstractC10760Rg.A0b(str2, str, '\n');
        C24750yX.A0C(strA0b);
        int iA01 = ECH.A01(strA0b);
        int i = 0;
        boolean z = false;
        while (i <= iA01) {
            int i2 = iA01;
            if (!z) {
                i2 = i;
            }
            boolean zA1K = AbstractC93764aE.A1K(strA0b, i2);
            if (z) {
                if (!zA1K) {
                    break;
                }
                iA01--;
            } else if (zA1K) {
                i++;
            } else {
                z = true;
            }
        }
        return AbstractC93754aD.A0o(iA01, i, strA0b);
    }

    @Override // p000X.HQH
    public /* bridge */ /* synthetic */ ImmutableList AJU(ThreadKey threadKey, BroadcastFlowIntentModel broadcastFlowIntentModel, String str) {
        LinkShareIntentModel linkShareIntentModel = (LinkShareIntentModel) broadcastFlowIntentModel;
        C24750yX.A0I(threadKey, linkShareIntentModel);
        return AL8(threadKey, linkShareIntentModel, str);
    }

    @Override // p000X.HQH
    public Class BH7() {
        return LinkShareIntentModel.class;
    }
}
