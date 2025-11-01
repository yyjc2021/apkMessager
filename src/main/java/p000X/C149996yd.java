package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import java.util.Comparator;

/* renamed from: X.6yd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C149996yd implements InterfaceC30102E8o {
    public final FbUserSession A01;
    public final C150006ye A02;
    public final C51X A00 = (C51X) C272118f.A01(68224);
    public final C150016yf A03 = (C150016yf) AbstractC272018e.A05(69377);

    public C149996yd(FbUserSession fbUserSession, Context context) {
        this.A02 = (C150006ye) AbstractC272018e.A07(context, 67170);
        this.A01 = fbUserSession;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [boolean] */
    @Override // p000X.InterfaceC30102E8o
    public Message A4r(ThreadKey threadKey, InterfaceC164647mX interfaceC164647mX) {
        Object obj;
        ?? A0V = C24750yX.A0V(interfaceC164647mX, threadKey);
        String string = null;
        if (interfaceC164647mX instanceof C5WZ) {
            C5WZ c5wz = (C5WZ) interfaceC164647mX;
            ImmutableList immutableList = c5wz.A01;
            if (!immutableList.isEmpty() && immutableList.size() <= A0V) {
                String strValueOf = c5wz.A0A;
                if (strValueOf == null) {
                    strValueOf = String.valueOf(this.A00.A02());
                }
                C150016yf c150016yf = this.A03;
                FbUserSession fbUserSession = this.A01;
                Object objA0U = AbstractC12100Xa.A0U(immutableList);
                C24750yX.A0C(objA0U);
                MediaResource mediaResourceA00 = c150016yf.A00(fbUserSession, (Photo) objA0U, A0V);
                Comparator comparator = MediaResource.A1H;
                C5VS c5vsA01 = C5VS.A01(mediaResourceA00);
                c5vsA01.A07(mediaResourceA00.A0R);
                c5vsA01.A0K = threadKey;
                c5vsA01.A0z = strValueOf;
                C186288pk c186288pk = (C186288pk) c5wz.B09(C113925Wb.A00);
                if (c186288pk != null && (obj = c186288pk.A00) != null) {
                    string = obj.toString();
                }
                c5vsA01.A0h = string;
                return this.A02.A00(fbUserSession, threadKey, AbstractC93734aB.A0p(c5vsA01), AbstractC156447Ve.A00(interfaceC164647mX), strValueOf);
            }
        }
        return null;
    }
}
