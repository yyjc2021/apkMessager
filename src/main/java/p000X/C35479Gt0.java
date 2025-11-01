package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.MontageShareIntentModel;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* renamed from: X.Gt0 */
/* loaded from: classes7.dex */
public final class C35479Gt0 implements HQH {
    public final C51X A00 = (C51X) C272118f.A01(68224);
    public final C34349GJi A01 = (C34349GJi) AbstractC272018e.A05(99989);

    @Override // p000X.HQH
    /* renamed from: A00 */
    public ImmutableList AL8(ThreadKey threadKey, MontageShareIntentModel montageShareIntentModel, String str) {
        ImmutableList immutableListCopyOf;
        ImmutableList immutableListBuild;
        C24750yX.A0I(threadKey, montageShareIntentModel);
        Message message = montageShareIntentModel.A00;
        if (message == null) {
            immutableListBuild = ImmutableList.m410of();
        } else {
            ImmutableList immutableList = message.A18;
            if (immutableList.isEmpty()) {
                String strValueOf = String.valueOf(this.A00.A02());
                C5QF c5qfA0k = ECF.A0k(message);
                c5qfA0k.A0V = threadKey;
                c5qfA0k.A1q = strValueOf;
                c5qfA0k.A1g = strValueOf;
                C5QF.A00(c5qfA0k, str);
                immutableListBuild = ImmutableList.m411of((Object) AbstractC93734aB.A0g(c5qfA0k));
            } else {
                ImmutableList.Builder builder = ImmutableList.builder();
                ImmutableList immutableListA00 = this.A01.A00(immutableList, threadKey.A1Q());
                C51X c51x = this.A00;
                int size = immutableListA00.size();
                if (size < 0) {
                    immutableListCopyOf = ImmutableList.m410of();
                } else {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (int i = 0; i < size; i++) {
                        C273418w.A0G(c51x.A00);
                        C18N.A1R(arrayListA0t, AbstractC09130Jc.A00());
                    }
                    Collections.sort(arrayListA0t);
                    immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
                }
                C24750yX.A0C(immutableListCopyOf);
                int size2 = immutableListA00.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    String string = immutableListCopyOf.get(i2).toString();
                    C5QF c5qfA0k2 = ECF.A0k(message);
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("sent.");
                    c5qfA0k2.A0D(AnonymousClass001.A0b(immutableListCopyOf.get(i2), sbA0k));
                    c5qfA0k2.A0V = threadKey;
                    c5qfA0k2.A1q = string;
                    c5qfA0k2.A1g = string;
                    c5qfA0k2.A0H((List) immutableListA00.get(i2));
                    if (i2 == 0) {
                        C5QF.A00(c5qfA0k2, str);
                    }
                    ECH.A1N(c5qfA0k2, builder);
                }
                immutableListBuild = builder.build();
            }
        }
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    @Override // p000X.HQH
    public /* bridge */ /* synthetic */ ImmutableList AJU(ThreadKey threadKey, BroadcastFlowIntentModel broadcastFlowIntentModel, String str) {
        MontageShareIntentModel montageShareIntentModel = (MontageShareIntentModel) broadcastFlowIntentModel;
        C24750yX.A0I(threadKey, montageShareIntentModel);
        return AL8(threadKey, montageShareIntentModel, str);
    }

    @Override // p000X.HQH
    public Class BH7() {
        return MontageShareIntentModel.class;
    }
}
