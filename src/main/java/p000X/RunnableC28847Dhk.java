package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.Dhk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28847Dhk implements Runnable {
    public static final String __redex_internal_original_name = "AvatarHotLikeStickerFetcher$fetchForEmojiInternal$1$1";
    public final /* synthetic */ InterfaceC30101E8n A00;
    public final /* synthetic */ List A01;
    public final /* synthetic */ List A02;
    public final /* synthetic */ boolean A03;

    public RunnableC28847Dhk(InterfaceC30101E8n interfaceC30101E8n, List list, List list2, boolean z) {
        this.A00 = interfaceC30101E8n;
        this.A01 = list;
        this.A02 = list2;
        this.A03 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC30101E8n interfaceC30101E8n = this.A00;
        List list = this.A01;
        boolean zIsEmpty = list.isEmpty();
        List list2 = this.A02;
        if (!zIsEmpty) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : list2) {
                if (list.contains(((BWS) obj).emoji.A00())) {
                    arrayListA0t.add(obj);
                }
            }
            list2 = arrayListA0t;
        }
        interfaceC30101E8n.Bqg(list2, this.A03);
    }
}
