package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.89v */
/* loaded from: classes5.dex */
public final class C1738489v {
    public C82Q A00;
    public ThreadKey A01;
    public ImmutableList A02;
    public List mediaMessageListeners;

    public static final ImmutableList A00(C82Q c82q, ImmutableList immutableList) {
        C24750yX.A0G(c82q, 1);
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            MediaMessageItem mediaMessageItem = (MediaMessageItem) c4ggA0e.next();
            Message messageAzZ = mediaMessageItem.AzZ();
            if (messageAzZ == null || !c82q.A01(messageAzZ)) {
                builder.add((Object) mediaMessageItem);
            }
        }
        return C1C4.A01(builder);
    }

    public static final ImmutableList A01(ImmutableList immutableList) {
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            MediaMessageItem mediaMessageItem = (MediaMessageItem) c4ggA0e.next();
            Message messageAzZ = mediaMessageItem.AzZ();
            if (messageAzZ == null || !C4IA.A03(messageAzZ)) {
                builder.add((Object) mediaMessageItem);
            }
        }
        return C1C4.A01(builder);
    }

    public final void A02(ThreadKey threadKey) {
        ThreadKey threadKey2;
        if (this.A02 == null || (threadKey2 = this.A01) == null || !threadKey.equals(threadKey2) || !threadKey.A15()) {
            return;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        ImmutableList immutableList = this.A02;
        if (immutableList != null) {
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (true) {
                int iIntValue = 0;
                if (!c4ggA0e.hasNext()) {
                    break;
                }
                String strAzM = ((MediaMessageItem) c4ggA0e.next()).AzM();
                Number number = (Number) mapA0w.get(strAzM);
                if (number != null) {
                    iIntValue = number.intValue();
                }
                AnonymousClass001.A1E(strAzM, mapA0w, iIntValue + 1);
            }
            C4GG c4ggA0e2 = C18N.A0e(immutableList);
            while (c4ggA0e2.hasNext()) {
                MediaMessageItem mediaMessageItem = (MediaMessageItem) c4ggA0e2.next();
                Number number2 = (Number) mapA0w.get(mediaMessageItem.AzM());
                if (number2 != null && number2.intValue() > 1) {
                    mediaMessageItem.CzI();
                }
            }
        }
    }

    public final void A03(ThreadKey threadKey) {
        if (this.A01 != null) {
            this.A02 = null;
            this.mediaMessageListeners.clear();
        }
        this.A01 = threadKey;
    }

    public final void A04(MediaMessageItem mediaMessageItem) {
        if (mediaMessageItem == null || mediaMessageItem.AyR() == null) {
            return;
        }
        if (this.A01 == null) {
            throw AnonymousClass001.A0O();
        }
        ImmutableList immutableList = this.A02;
        if (immutableList != null) {
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                MediaMessageItem mediaMessageItem2 = (MediaMessageItem) c4ggA0e.next();
                String strAyR = mediaMessageItem2.AyR();
                if (strAyR == null || !strAyR.equals(mediaMessageItem.AyR())) {
                    builder.add((Object) mediaMessageItem2);
                } else {
                    builder.add((Object) mediaMessageItem);
                }
            }
            this.A02 = builder.build();
        }
    }

    public final void A05(ImmutableList immutableList) {
        if (this.A01 == null) {
            throw AnonymousClass001.A0O();
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.addAll(A00(this.A00, A01(immutableList)));
        ImmutableList immutableList2 = this.A02;
        if (immutableList2 != null) {
            builder.addAll(immutableList2);
        }
        this.A02 = builder.build();
    }
}
