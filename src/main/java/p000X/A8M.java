package p000X;

import android.content.Context;
import android.view.View;
import android.widget.AdapterView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;

/* loaded from: classes5.dex */
public final class A8M implements AdapterView.OnItemClickListener {
    public final /* synthetic */ C197979Vu A00;

    public A8M(C197979Vu c197979Vu) {
        this.A00 = c197979Vu;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab  */
    @Override // android.widget.AdapterView.OnItemClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        FbUserSession fbUserSession;
        boolean zA1X;
        boolean zA0Q;
        C185018n1 c185018n1;
        Context context;
        AnonymousClass463 anonymousClass463;
        C9UY c9uy;
        C197979Vu c197979Vu = this.A00;
        C205849pd c205849pd = c197979Vu.A0C;
        if (c205849pd != null) {
            C9A2 c9a2 = c197979Vu.A0D;
            if (c9a2 == null) {
                C24750yX.A0O("phonePickerAdapter");
                throw C0RU.createAndThrow();
            }
            if (c9a2.A03) {
                zA0Q = true;
                if (c9a2.A02) {
                    if (i != 1) {
                        if (i != 0 || !c9a2.A02) {
                            return;
                        }
                        fbUserSession = c197979Vu.A03;
                        UserKey userKey = c197979Vu.A0F;
                        zA1X = false;
                        zA0Q = C24750yX.A0Q(0, fbUserSession, userKey);
                        c185018n1 = c205849pd.A00;
                        ThreadKey threadKey = c185018n1.A02;
                        if (threadKey == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (threadKey.A12()) {
                            String str = userKey.f3830id;
                            C24750yX.A0C(str);
                            Long lA0g = AbstractC18180ln.A0g(str);
                            if (lA0g != null) {
                                Context context2 = c185018n1.A00;
                                if (context2 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                ((C125125um) AbstractC272018e.A05(66084)).A05(context2, fbUserSession, c185018n1.A02, c185018n1.A05, lA0g.longValue(), zA0Q);
                            }
                        } else {
                            context = c185018n1.A00;
                            if (context == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            anonymousClass463 = (AnonymousClass463) C1C7.A02(null, fbUserSession, 66124);
                            ThreadKey threadKey2 = c185018n1.A02;
                            if (threadKey2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            long j2 = threadKey2.A02;
                            String str2 = c185018n1.A05;
                            if (str2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            c9uy = new C9UY(threadKey2, null, C18O.A0e(), str2, null, C92K.A00(str2), null, j2, zA0Q, zA0Q, false, false);
                            anonymousClass463.A0F(context, fbUserSession, c9uy);
                        }
                    }
                } else if (i != 0) {
                    return;
                }
                fbUserSession = c197979Vu.A03;
                UserKey userKey2 = c197979Vu.A0F;
                zA1X = AbstractC165627oS.A1X(1, fbUserSession, userKey2);
                c185018n1 = c205849pd.A00;
                ThreadKey threadKey3 = c185018n1.A02;
                if (threadKey3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (threadKey3.A12()) {
                    String str3 = userKey2.f3830id;
                    C24750yX.A0C(str3);
                    Long lA0g2 = AbstractC18180ln.A0g(str3);
                    if (lA0g2 != null) {
                        Context context3 = c185018n1.A00;
                        if (context3 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        ((C125125um) AbstractC272018e.A05(66084)).A05(context3, fbUserSession, c185018n1.A02, c185018n1.A06, lA0g2.longValue(), zA1X);
                    }
                } else {
                    context = c185018n1.A00;
                    if (context == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    anonymousClass463 = (AnonymousClass463) C1C7.A02(null, fbUserSession, 66124);
                    ThreadKey threadKey4 = c185018n1.A02;
                    if (threadKey4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    long j3 = threadKey4.A02;
                    String str4 = c185018n1.A06;
                    if (str4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c9uy = new C9UY(threadKey4, null, C18O.A0e(), str4, null, C92K.A00(str4), null, j3, zA1X, true, zA1X, zA1X);
                    anonymousClass463.A0F(context, fbUserSession, c9uy);
                }
            }
            DialogInterfaceC37358Hog dialogInterfaceC37358Hog = c185018n1.A01;
            if (dialogInterfaceC37358Hog != null) {
                dialogInterfaceC37358Hog.dismiss();
            }
            C145066pr c145066pr = c185018n1.A03;
            if (c145066pr != null) {
                C145056pq c145056pq = c145066pr.A00;
                c145056pq.A02 = zA0Q;
                c145056pq.A03 = zA1X;
            }
        }
    }
}
