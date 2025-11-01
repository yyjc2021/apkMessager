package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.FtB, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33647FtB {
    public final InterfaceC36396HQv A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    public C33647FtB(Context context, FbUserSession fbUserSession, C61632qs c61632qs, C33746Fuv c33746Fuv, String str) {
        C34706Gdy c34706Gdy;
        switch (str.hashCode()) {
            case -2086523440:
                if (str.equals("ActiveNow")) {
                    C34707Gdz c34707Gdz = new C34707Gdz();
                    c34707Gdz.A02 = C1Y9.A02;
                    c34707Gdz.A05 = C1YE.A01;
                    c34707Gdz.A00 = context;
                    c34707Gdz.A04 = c33746Fuv;
                    c34707Gdz.A03 = c61632qs;
                    c34707Gdz.A01 = fbUserSession;
                    c34706Gdy = c34707Gdz;
                    break;
                }
                throw C18P.A0h(str);
            case -1944197537:
                if (str.equals("Highlights")) {
                    C34709Ge1 c34709Ge1 = new C34709Ge1();
                    c34709Ge1.A02 = C1Y9.A02;
                    c34709Ge1.A05 = C1YE.A01;
                    c34709Ge1.A00 = context;
                    c34709Ge1.A04 = c33746Fuv;
                    c34709Ge1.A03 = c61632qs;
                    c34709Ge1.A01 = fbUserSession;
                    c34706Gdy = c34709Ge1;
                    break;
                }
                throw C18P.A0h(str);
            case -1907941713:
                if (str.equals("People")) {
                    C34710Ge2 c34710Ge2 = new C34710Ge2();
                    c34710Ge2.A02 = C1Y9.A02;
                    c34710Ge2.A05 = C1YE.A01;
                    c34710Ge2.A00 = context;
                    c34710Ge2.A04 = c33746Fuv;
                    c34710Ge2.A03 = c61632qs;
                    c34710Ge2.A01 = fbUserSession;
                    c34706Gdy = c34710Ge2;
                    break;
                }
                throw C18P.A0h(str);
            case -1822397330:
                if (str.equals("SeeAll")) {
                    C34708Ge0 c34708Ge0 = new C34708Ge0();
                    c34708Ge0.A02 = C1Y9.A02;
                    c34708Ge0.A05 = C1YE.A01;
                    c34708Ge0.A00 = context;
                    c34708Ge0.A04 = c33746Fuv;
                    c34708Ge0.A03 = c61632qs;
                    c34708Ge0.A01 = fbUserSession;
                    c34706Gdy = c34708Ge0;
                    break;
                }
                throw C18P.A0h(str);
            case -1393685257:
                if (str.equals("Montage")) {
                    C34706Gdy c34706Gdy2 = new C34706Gdy();
                    c34706Gdy2.A02 = C1Y9.A02;
                    c34706Gdy2.A05 = C1YE.A01;
                    c34706Gdy2.A00 = context;
                    c34706Gdy2.A04 = c33746Fuv;
                    c34706Gdy2.A03 = c61632qs;
                    c34706Gdy2.A01 = fbUserSession;
                    c34706Gdy = c34706Gdy2;
                    break;
                }
                throw C18P.A0h(str);
            default:
                throw C18P.A0h(str);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c34706Gdy;
    }
}
