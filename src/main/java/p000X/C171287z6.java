package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.7z6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C171287z6 implements InterfaceC30531Og {
    public final FbUserSession A00;
    public final C273418w A01;
    public final ThreadKey A02;
    public final C0K4 A03;
    public final Context A04;

    public C171287z6(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(threadKey, 3);
        this.A04 = context;
        this.A00 = fbUserSession;
        this.A02 = threadKey;
        this.A01 = C273318u.A01(context, 99702);
        this.A03 = AnonymousClass016.A00(C0RG.A01, new C186568qF(this, 29));
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        List<InterfaceC164647mX> list;
        boolean z;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered")) {
            OnNewMessagesRendered onNewMessagesRendered = (OnNewMessagesRendered) interfaceC872644c;
            C24750yX.A0G(onNewMessagesRendered, 0);
            if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321254229624231L)) {
                return;
            } else {
                list = onNewMessagesRendered.A00;
            }
        } else {
            if (!str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered")) {
                throw C18P.A0c(str);
            }
            OnInitialMessagesRendered onInitialMessagesRendered = (OnInitialMessagesRendered) interfaceC872644c;
            C24750yX.A0G(onInitialMessagesRendered, 0);
            list = onInitialMessagesRendered.A00;
        }
        FbUserSession fbUserSession = this.A00;
        C4A5 c4a5A03 = C1CO.A03();
        ThreadKey threadKey = this.A02;
        int iAxI = (int) ((MobileConfigUnsafeContext) c4a5A03).AxI(threadKey.A1S() ? 72624267727996499L : 72624267728062036L);
        C149496xo c149496xo = new C149496xo(fbUserSession, threadKey);
        ArrayList arrayList = new ArrayList();
        loop0: for (InterfaceC164647mX interfaceC164647mX : list) {
            if (!((AbstractC187088rA) interfaceC164647mX).A0F && (interfaceC164647mX instanceof C5WZ)) {
                C5WZ c5wz = (C5WZ) interfaceC164647mX;
                C4GG it = c5wz.A01.iterator();
                C24750yX.A0C(it);
                while (it.hasNext()) {
                    Photo photo = (Photo) it.next();
                    Uri uriA04 = C0C4.A04(photo.A0G);
                    C24750yX.A0C(uriA04);
                    arrayList.add(uriA04);
                    if (((Boolean) this.A03.getValue()).booleanValue() && photo.A0I) {
                        long jA00 = C66I.A00(uriA04);
                        String str2 = c5wz.A08;
                        c149496xo.Bj8(jA00 == -1 ? null : Long.valueOf(jA00), Long.valueOf(((AbstractC187088rA) c5wz).A02), photo, str2, c5wz.A0F, true);
                    }
                    if (arrayList.size() >= iAxI) {
                        break loop0;
                    }
                }
            }
        }
        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
            z = false;
        } else {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (C66I.A01((Uri) it2.next())) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        ((C123085qr) this.A01.A00.get()).A0C(fbUserSession, CallerContext.A0B("FullScreenImagePrefetchHandler"), null, C0RG.A15, null, arrayList, z, ((Boolean) this.A03.getValue()).booleanValue());
    }
}
