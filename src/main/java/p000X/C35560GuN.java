package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.ExecutionException;

/* renamed from: X.GuN */
/* loaded from: classes7.dex */
public final class C35560GuN implements EAK {
    public static final Function A00 = new H75(15);

    @Override // p000X.EAK
    public C2AH Ajp(FbUserSession fbUserSession, ThreadKey threadKey, String str) throws NumberFormatException {
        C34626Gcc c34626Gcc = (C34626Gcc) C1C7.A04(fbUserSession, 99149);
        long j = Long.parseLong(str);
        SettableFuture settableFutureA0f = C18N.A0f();
        ImmutableList.Builder builder = ImmutableList.builder();
        try {
            MailboxFeature mailboxFeature = (MailboxFeature) c34626Gcc.A01.get();
            long jA0w = threadKey.A0w();
            Long lValueOf = Long.valueOf(j);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C35646Gwv(29, jA0w, mailboxFutureImplA04, mailboxFeature, lValueOf), false);
            ECS ecsA0e = AbstractC22352AkD.A0e(mailboxFutureImplA04.get());
            if (ecsA0e == null) {
                C18960nH.A0E(C34626Gcc.__redex_internal_original_name, "devices is null");
            } else {
                for (int i = 0; i < C18N.A04(ecsA0e); i++) {
                    if (ecsA0e.mResultSet.getString(i, 1) == null) {
                        C18960nH.A0E(C34626Gcc.__redex_internal_original_name, StringFormatUtil.formatStrLocaleSafe("no device instance id in row: %d", Integer.valueOf(i)));
                    } else {
                        String strA16 = AbstractC93734aB.A16(ecsA0e, i, 1);
                        byte[] bArrA05 = null;
                        if (strA16 != null) {
                            try {
                                bArrA05 = AbstractC29151Hw.A01.A05(strA16);
                            } catch (Exception e) {
                                C18960nH.A0H("TincanUtil", AbstractC10760Rg.A0Z("Undecodable instance id : ", strA16), e);
                            }
                        }
                        Preconditions.checkNotNull(bArrA05);
                        builder.add((Object) bArrA05);
                    }
                }
            }
            settableFutureA0f.set(builder.build());
            return C2AA.A01(A00, settableFutureA0f);
        } catch (InterruptedException | ExecutionException e2) {
            C1NI.A00(C34626Gcc.__redex_internal_original_name, C0RG.A00, "Failed to load secure message devices from msys db");
            throw new RuntimeException("Failed to load secure message devices from msys db", e2);
        }
    }

    @Override // p000X.EAK
    public Integer AsB() {
        return C0RG.A01;
    }

    @Override // p000X.EAK
    public ListenableFuture B0c(FbUserSession fbUserSession, String str, boolean z) {
        return ECH.A0o();
    }
}
