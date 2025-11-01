package p000X;

import com.facebook.messengerpsi.mca.MailboxMessengerPSIJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.model.StickerCapabilities;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Nry */
/* loaded from: classes9.dex */
public final class C49638Nry implements MailboxCallback {

    /* renamed from: $t */
    public final int f2910$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public C49638Nry(Object obj, Object obj2, String str, int i) {
        this.f2910$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v7, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Iterable, java.util.List] */
    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        MailboxNullable mailboxNullableA0R;
        L7S l7sA00;
        String str;
        String str2;
        int i;
        ?? A0t;
        switch (this.f2910$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 13);
                str = "MCAMailboxGIF";
                str2 = "GifSearchResultsQuery";
                i = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i, i, str, str2, l7sA00);
                break;
            case 1:
                MailboxMessengerPSIJNI.dispatchVOO(4, obj, this.A02);
                ((MailboxObservableImpl) this.A01).setResult(null);
                break;
            case 2:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 49);
                str = "MCAMailboxQP";
                str2 = "ChatEntityClickMetadataByMessageId";
                i = 0;
                L7B l7b = C479629e.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i, i, str, str2, l7sA00);
                break;
            case 3:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 67);
                str = "MCAMailboxStickerPicker";
                str2 = "FetchSavedStickerFromClientTable";
                i = 0;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i, i, str, str2, l7sA00);
                break;
            default:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                C46294Lvm c46294Lvm = (C46294Lvm) mailboxNullable.value;
                if (c46294Lvm == null || C18N.A04(c46294Lvm) <= 0) {
                    c46294Lvm = null;
                }
                String str3 = this.A02;
                C71L c71l = (C71L) this.A01;
                if (!str3.equals(c71l.A04)) {
                    c71l.A04 = str3;
                    c71l.A05 = C17700kr.A00;
                }
                C0C9 c0c9 = (C0C9) C273418w.A0D(c71l.A0A);
                C24750yX.A0G(c0c9, 0);
                if (c46294Lvm == null || C18N.A04(c46294Lvm) <= 0) {
                    A0t = C17700kr.A00;
                } else {
                    A0t = AnonymousClass001.A0t();
                    StickerCapabilities stickerCapabilitiesA00 = AbstractC1718680i.A00();
                    int iA04 = C18N.A04(c46294Lvm);
                    for (int i2 = 0; i2 < iA04; i2++) {
                        if (!c46294Lvm.mResultSet.getBoolean(i2, 23)) {
                            A0t.add(C71L.A01(c0c9, c46294Lvm, null, stickerCapabilitiesA00, c71l, i2));
                        }
                    }
                }
                ArrayList arrayListA1R = AnonymousClass177.A1R(A0t);
                Iterator it = A0t.iterator();
                while (it.hasNext()) {
                    arrayListA1R.add(new C40884JWn((Sticker) it.next(), C0RG.A00));
                }
                ArrayList arrayListA0e = AbstractC12100Xa.A0e(c71l.A05, arrayListA1R);
                c71l.A05 = arrayListA0e;
                ((AbstractC62992t9) this.A00).set(C71L.A02(arrayListA0e));
                break;
        }
    }
}
