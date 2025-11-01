package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.FtC, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33648FtC {
    public final InterfaceC36328HOd A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    public C33648FtC(Context context, C0X0 c0x0, C2w4 c2w4, FbUserSession fbUserSession, C33758FvC c33758FvC, C48U c48u, MontageBucketPreview montageBucketPreview, GBI gbi, Note note, User user, String str, String str2, int i, boolean z) {
        C34717GeA c34717GeA;
        switch (str.hashCode()) {
            case -1581024098:
                if (str.equals("ContactMenuItemsForUniversalSearchContacts")) {
                    C34717GeA c34717GeA2 = new C34717GeA();
                    c34717GeA2.A06 = C1Y9.A02;
                    c34717GeA2.A01 = -1;
                    c34717GeA2.A0A = C1YE.A01;
                    c34717GeA2.A02 = context;
                    c34717GeA2.A0D = user;
                    c34717GeA2.A03 = c0x0;
                    c34717GeA2.A00 = i;
                    c34717GeA2.A0E = str2;
                    c34717GeA2.A05 = fbUserSession;
                    c34717GeA2.A07 = c33758FvC;
                    c34717GeA2.A04 = c2w4;
                    c34717GeA2.A0B = gbi;
                    c34717GeA2.A0C = note;
                    c34717GeA2.A09 = montageBucketPreview;
                    c34717GeA2.A08 = c48u;
                    c34717GeA = c34717GeA2;
                    break;
                }
                throw C18P.A0h(str);
            case -1461278583:
                if (str.equals("ContactMenuItemsForActiveNowTrayMemoryPog")) {
                    Ge6 ge6 = new Ge6();
                    ge6.A04 = C1Y9.A02;
                    ge6.A00 = -1;
                    ge6.A08 = C1YE.A01;
                    ge6.A01 = context;
                    ge6.A0B = user;
                    ge6.A02 = c0x0;
                    ge6.A03 = fbUserSession;
                    ge6.A05 = c33758FvC;
                    ge6.A09 = gbi;
                    ge6.A0A = note;
                    ge6.A07 = montageBucketPreview;
                    ge6.A06 = c48u;
                    c34717GeA = ge6;
                    break;
                }
                throw C18P.A0h(str);
            case -1260310276:
                if (str.equals("ContactMenuItemsForActiveNowTrayUnreadReelsPog")) {
                    C34714Ge7 c34714Ge7 = new C34714Ge7();
                    c34714Ge7.A04 = C1Y9.A02;
                    c34714Ge7.A00 = -1;
                    c34714Ge7.A08 = C1YE.A01;
                    c34714Ge7.A01 = context;
                    c34714Ge7.A0B = user;
                    c34714Ge7.A02 = c0x0;
                    c34714Ge7.A03 = fbUserSession;
                    c34714Ge7.A05 = c33758FvC;
                    c34714Ge7.A09 = gbi;
                    c34714Ge7.A0A = note;
                    c34714Ge7.A07 = montageBucketPreview;
                    c34714Ge7.A06 = c48u;
                    c34717GeA = c34714Ge7;
                    break;
                }
                throw C18P.A0h(str);
            case -1001497954:
                if (str.equals("ContactMenuItemsForActiveNowTray")) {
                    C34719GeC c34719GeC = new C34719GeC();
                    c34719GeC.A06 = C1Y9.A02;
                    c34719GeC.A01 = -1;
                    c34719GeC.A0A = C1YE.A01;
                    c34719GeC.A02 = context;
                    c34719GeC.A0D = user;
                    c34719GeC.A03 = c0x0;
                    c34719GeC.A00 = i;
                    c34719GeC.A0E = str2;
                    c34719GeC.A05 = fbUserSession;
                    c34719GeC.A07 = c33758FvC;
                    c34719GeC.A04 = c2w4;
                    c34719GeC.A0B = gbi;
                    c34719GeC.A0C = note;
                    c34719GeC.A09 = montageBucketPreview;
                    c34719GeC.A08 = c48u;
                    c34719GeC.A0F = z;
                    c34717GeA = c34719GeC;
                    break;
                }
                throw C18P.A0h(str);
            case -767411438:
                if (str.equals("ContactMenuItemsForUniversalSearchPYMK")) {
                    C34715Ge8 c34715Ge8 = new C34715Ge8();
                    c34715Ge8.A04 = C1Y9.A02;
                    c34715Ge8.A00 = -1;
                    c34715Ge8.A08 = C1YE.A01;
                    c34715Ge8.A01 = context;
                    c34715Ge8.A0B = user;
                    c34715Ge8.A02 = c0x0;
                    c34715Ge8.A03 = fbUserSession;
                    c34715Ge8.A05 = c33758FvC;
                    c34715Ge8.A09 = gbi;
                    c34715Ge8.A0A = note;
                    c34715Ge8.A07 = montageBucketPreview;
                    c34715Ge8.A06 = c48u;
                    c34717GeA = c34715Ge8;
                    break;
                }
                throw C18P.A0h(str);
            case -47420139:
                if (str.equals("ContactMenuItemsForContactManager")) {
                    C34718GeB c34718GeB = new C34718GeB();
                    c34718GeB.A04 = C1Y9.A02;
                    c34718GeB.A00 = -1;
                    c34718GeB.A08 = C1YE.A01;
                    c34718GeB.A01 = context;
                    c34718GeB.A0B = user;
                    c34718GeB.A02 = c0x0;
                    c34718GeB.A03 = fbUserSession;
                    c34718GeB.A05 = c33758FvC;
                    c34718GeB.A09 = gbi;
                    c34718GeB.A0A = note;
                    c34718GeB.A07 = montageBucketPreview;
                    c34718GeB.A06 = c48u;
                    c34718GeB.A0C = z;
                    c34717GeA = c34718GeB;
                    break;
                }
                throw C18P.A0h(str);
            case 322464245:
                if (str.equals("ContactMenuItemsForUniversalSearchNoncontacts")) {
                    C34716Ge9 c34716Ge9 = new C34716Ge9();
                    c34716Ge9.A06 = C1Y9.A02;
                    c34716Ge9.A01 = -1;
                    c34716Ge9.A0A = C1YE.A01;
                    c34716Ge9.A02 = context;
                    c34716Ge9.A0D = user;
                    c34716Ge9.A03 = c0x0;
                    c34716Ge9.A00 = i;
                    c34716Ge9.A0E = str2;
                    c34716Ge9.A05 = fbUserSession;
                    c34716Ge9.A07 = c33758FvC;
                    c34716Ge9.A04 = c2w4;
                    c34716Ge9.A0B = gbi;
                    c34716Ge9.A0C = note;
                    c34716Ge9.A09 = montageBucketPreview;
                    c34716Ge9.A08 = c48u;
                    c34717GeA = c34716Ge9;
                    break;
                }
                throw C18P.A0h(str);
            case 2119816138:
                if (str.equals("ContactMenuItemsForNotePromptPog")) {
                    C34713Ge5 c34713Ge5 = new C34713Ge5();
                    c34713Ge5.A04 = C1Y9.A02;
                    c34713Ge5.A00 = -1;
                    c34713Ge5.A08 = C1YE.A01;
                    c34713Ge5.A01 = context;
                    c34713Ge5.A0B = user;
                    c34713Ge5.A02 = c0x0;
                    c34713Ge5.A03 = fbUserSession;
                    c34713Ge5.A05 = c33758FvC;
                    c34713Ge5.A09 = gbi;
                    c34713Ge5.A0A = note;
                    c34713Ge5.A07 = montageBucketPreview;
                    c34713Ge5.A06 = c48u;
                    c34717GeA = c34713Ge5;
                    break;
                }
                throw C18P.A0h(str);
            default:
                throw C18P.A0h(str);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c34717GeA;
    }
}
