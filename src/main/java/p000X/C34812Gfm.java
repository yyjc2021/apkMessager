package p000X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.threadview.model.note.NoteMetadata;
import java.nio.ByteBuffer;
import java.util.Locale;
import org.json.JSONException;

/* renamed from: X.Gfm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34812Gfm implements AnonymousClass495 {
    public final /* synthetic */ Uri A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ InterfaceC113135Si A02;
    public final /* synthetic */ Message A03;
    public final /* synthetic */ C34672GdQ A04;
    public final /* synthetic */ Sticker A05;
    public final /* synthetic */ Sticker A06;
    public final /* synthetic */ Long A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;

    public C34812Gfm(Uri uri, FbUserSession fbUserSession, InterfaceC113135Si interfaceC113135Si, Message message, C34672GdQ c34672GdQ, Sticker sticker, Sticker sticker2, Long l, String str, String str2) {
        this.A01 = fbUserSession;
        this.A03 = message;
        this.A08 = str;
        this.A07 = l;
        this.A06 = sticker;
        this.A00 = uri;
        this.A04 = c34672GdQ;
        this.A09 = str2;
        this.A05 = sticker2;
        this.A02 = interfaceC113135Si;
    }

    public static final String A00(String str) {
        Locale locale = Locale.US;
        C24750yX.A0D(locale);
        String strA1B = AbstractC93734aB.A1B(locale, str);
        return AbstractC18130li.A0V(strA1B, "webp", false) ? "image/webp" : (AbstractC18130li.A0V(strA1B, "jpeg", false) || AbstractC18130li.A0V(strA1B, "jpg", false)) ? "image/jpeg" : AbstractC18130li.A0V(strA1B, "png", false) ? "image/png" : "";
    }

    @Override // p000X.AnonymousClass495
    public void BtJ(C4AG c4ag) {
        C24750yX.A0G(c4ag, 0);
        c4ag.AGF();
    }

    @Override // p000X.AnonymousClass495
    public void C4U(C4AG c4ag) {
        C24750yX.A0G(c4ag, 0);
        c4ag.AGF();
    }

    @Override // p000X.AnonymousClass495
    public void CHJ(C4AG c4ag) {
        C1070751e c1070751eA07;
        int iIntValue;
        String str;
        Long l;
        C190878yk c190878yk;
        C24750yX.A0G(c4ag, 0);
        try {
            if (c4ag.BXc() && c4ag.BAr() != null) {
                Object objBAr = c4ag.BAr();
                if (objBAr == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Object objA09 = ((C2D2) objBAr).A09();
                C24750yX.A0K(objA09, "null cannot be cast to non-null type com.facebook.imagepipeline.image.CloseableBitmap");
                C2D5 c2d5 = (C2D5) objA09;
                Bitmap bitmap = c2d5.A04;
                C24750yX.A0C(bitmap);
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getRowBytes() * bitmap.getHeight());
                String strA0c = AnonymousClass001.A0c("image_format", c2d5.Anh());
                if (strA0c == null) {
                    strA0c = "";
                }
                bitmap.copyPixelsToBuffer(byteBufferAllocate);
                FbUserSession fbUserSession = this.A01;
                C37781kC c37781kC = (C37781kC) AbstractC29061Hl.A06(fbUserSession, 65700);
                Message message = this.A03;
                Integer num = message.A1Q;
                if (num == null || (!((iIntValue = num.intValue()) == 7 || iIntValue == 28) || (str = this.A08) == null || (l = this.A07) == null)) {
                    ThreadKey threadKey = message.A0V;
                    if (threadKey == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    long j = threadKey.A01;
                    Sticker sticker = this.A06;
                    String str2 = sticker.A0D;
                    String string = this.A00.toString();
                    C34672GdQ c34672GdQ = this.A04;
                    CallerContext callerContext = C34672GdQ.A06;
                    String strA00 = ((C32894FeE) C273418w.A0D(c34672GdQ.A02)).A00(fbUserSession, sticker);
                    byte[] bArrArray = byteBufferAllocate.array();
                    String strA002 = A00(strA0c);
                    String str3 = this.A05.A0E;
                    InterfaceC113135Si interfaceC113135Si = this.A02;
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c37781kC, 0);
                    c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
                    int iA03 = AbstractC62092re.A03(c1070751eA07, "mCATamAttachmentManagerSendStickerMessage");
                    C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new C35668Gxr(interfaceC113135Si, c1070751eA07, c37781kC, str2, string, strA00, strA002, str3, bArrArray, iA03, height, width, j), false), iA03);
                } else {
                    EES ees = new EES();
                    NoteMetadata noteMetadata = message.A0v;
                    EZQ ezq = (noteMetadata == null || (c190878yk = noteMetadata.A00) == null) ? null : new EZQ(c190878yk.A00);
                    try {
                        if (ezq == null) {
                            AbstractC93734aB.A1Z("note_metadata", ees.A00);
                        } else {
                            AbstractC93734aB.A1O(ees, ezq.A00, "note_metadata");
                        }
                    } catch (JSONException unused) {
                    }
                    C113765Vi c113765Vi = new C113765Vi(ees.A00);
                    ThreadKey threadKey2 = message.A0V;
                    if (threadKey2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    long j2 = threadKey2.A01;
                    long jLongValue = l.longValue();
                    Sticker sticker2 = this.A06;
                    String str4 = sticker2.A0D;
                    String string2 = this.A00.toString();
                    C34672GdQ c34672GdQ2 = this.A04;
                    CallerContext callerContext2 = C34672GdQ.A06;
                    String strA003 = ((C32894FeE) C273418w.A0D(c34672GdQ2.A02)).A00(fbUserSession, sticker2);
                    String strValueOf = String.valueOf((int) byteBufferAllocate.array()[0]);
                    String strA004 = A00(strA0c);
                    String str5 = this.A09;
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(c37781kC, 0);
                    c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P2);
                    int iA02 = AbstractC62092re.A02(c1070751eA07, "runTamClientNoteStickerReply");
                    C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P2, new C59101TiE(c113765Vi, c1070751eA07, c37781kC, str, str4, string2, strA003, strValueOf, strA004, str5, iA02, height, width, j2, jLongValue), false), iA02);
                }
                C24750yX.A0F(c1070751eA07);
            }
        } finally {
            c4ag.AGF();
        }
    }

    @Override // p000X.AnonymousClass495
    public void CN0(C4AG c4ag) {
    }
}
