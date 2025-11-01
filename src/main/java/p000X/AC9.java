package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.facebook.fury.context.ReqContext;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.reactions.MessageReactionsOverlayFragment;
import com.google.common.base.Objects;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

/* loaded from: classes5.dex */
public final class AC9 implements InterfaceC21950Ad9 {

    /* renamed from: $t */
    public final int f767$t;
    public final Object A00;

    @NeverInline
    public AC9(Object obj, int i) {
        this.f767$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x0071 A[Catch: all -> 0x011e, TryCatch #1 {all -> 0x011e, blocks: (B:80:0x0011, B:82:0x0015, B:84:0x0021, B:86:0x0032, B:87:0x003a, B:88:0x003f, B:90:0x0043, B:91:0x004c, B:93:0x0054, B:95:0x005c, B:96:0x0071, B:98:0x007f, B:100:0x00b3, B:101:0x00b5, B:105:0x00d0, B:106:0x00ff, B:108:0x0105), top: B:149:0x0011 }] */
    @Override // p000X.InterfaceC21950Ad9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean CEl(MenuDialogItem menuDialogItem, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        Message message;
        C0NH c0nhA0I;
        String str;
        if (this.f767$t != 0) {
            z = false;
            ReqContext reqContextA04 = C03H.A04("ThreadItemContextMenuHandler", 0);
            try {
                if ((obj instanceof Bundle) && (message = (Message) ((Bundle) obj).getParcelable("rowMessage")) != null) {
                    C134776Tz c134776Tz = (C134776Tz) this.A00;
                    HashMap mapA01 = C134776Tz.A01(message, c134776Tz);
                    InterfaceC1519378y interfaceC1519378y = c134776Tz.A0X;
                    ThreadSummary threadSummaryBJ8 = interfaceC1519378y.BJ8();
                    boolean zCEj = false;
                    if (threadSummaryBJ8 == null) {
                        c0nhA0I = C18N.A0I(c134776Tz.A09);
                        str = "Context Menu Invalid State: ThreadSummary null";
                    } else if (c134776Tz.A01 == null) {
                        c0nhA0I = C18N.A0I(c134776Tz.A09);
                        str = "Context Menu Invalid State: mRootView null";
                    } else {
                        ThreadKey threadKey = threadSummaryBJ8.A0i;
                        if (!ThreadKey.A0j(threadKey)) {
                            ThreadKey threadKey2 = message.A0V;
                            if (Objects.equal(threadKey2, threadKey)) {
                                int i = menuDialogItem.A02;
                                InterfaceC22216Aht interfaceC22216Aht = (InterfaceC22216Aht) mapA01.get(Integer.valueOf(i));
                                if (interfaceC22216Aht != null) {
                                    C34360GJv c34360GJv = (C34360GJv) c134776Tz.A08.get();
                                    String strAch = interfaceC22216Aht.Ach();
                                    C24750yX.A0G(strAch, 0);
                                    ((C134986Uu) C273418w.A0D(c34360GJv.A00)).A01(strAch);
                                    Context context = c134776Tz.A0S.getContext();
                                    View view = c134776Tz.A01;
                                    C0X0 childFragmentManager = c134776Tz.A0W.getChildFragmentManager();
                                    InterfaceC165037nE interfaceC165037nE = c134776Tz.A0V;
                                    InterfaceC141096ir interfaceC141096ir = c134776Tz.A0R;
                                    ThreadSummary threadSummary = interfaceC1519378y.AiQ().A03;
                                    zCEj = interfaceC22216Aht.CEj(context, view, childFragmentManager, menuDialogItem, message, threadSummaryBJ8, interfaceC141096ir, interfaceC165037nE, c134776Tz.A04, threadSummary != null ? threadSummary.A2L : false);
                                } else {
                                    if (i == 3) {
                                        C0M4 c0m4 = c134776Tz.A08;
                                        ((C134986Uu) C273418w.A0D(((C34360GJv) c0m4.get()).A00)).A01("CLick on Menu Item: Details");
                                        ((C34360GJv) c0m4.get()).A01("MENU_ITEM_DETAILS");
                                        c134776Tz.A0V.DAL(new C6CV(message.A1f, message.A1q));
                                    } else if (i == FN2.A10.f1747id) {
                                        ((C9h9) c134776Tz.A0J.get()).A00(c134776Tz.A0W.getChildFragmentManager(), C18O.A0g(threadKey), message.A1f);
                                    }
                                    z = true;
                                }
                            } else {
                                C18N.A0I(c134776Tz.A09).DBI("ThreadItemContextMenuHandler", String.format("Context Menu Invalid State: Message threadKey (%s) and ThreadSummary threadKey (%s) do not match", threadKey2, threadKey));
                            }
                            z = zCEj;
                        }
                    }
                    c0nhA0I.DBI("ThreadItemContextMenuHandler", str);
                    z = zCEj;
                }
                if (reqContextA04 != null) {
                    reqContextA04.close();
                }
            } catch (Throwable th) {
                if (reqContextA04 != null) {
                    try {
                        reqContextA04.close();
                        throw th;
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        throw th;
                    }
                }
                throw th;
            }
        } else {
            MessageReactionsOverlayFragment messageReactionsOverlayFragment = (MessageReactionsOverlayFragment) this.A00;
            messageReactionsOverlayFragment.A00 = menuDialogItem.A02;
            String str2 = menuDialogItem.A07;
            Message message2 = messageReactionsOverlayFragment.A05;
            ParticipantInfo participantInfo = message2 != null ? message2.A0L : null;
            C8VR c8vr = messageReactionsOverlayFragment.A09;
            if (message2 != null && participantInfo != null && c8vr != null) {
                String strA0h = !messageReactionsOverlayFragment.A0A.A00() ? AnonymousClass001.A0h(messageReactionsOverlayFragment.A0A.A00.iterator()) : null;
                String str3 = messageReactionsOverlayFragment.A04 == null ? "awareness_plus" : "long_tap";
                String str4 = participantInfo.A0G.f3830id;
                ThreadSummary threadSummary2 = messageReactionsOverlayFragment.A06;
                c8vr.A01(message2, threadSummary2 != null ? Integer.valueOf(threadSummary2.A1B.size()) : null, str3, str2, strA0h, strA0h, str4);
            }
            z = false;
            MessageReactionsOverlayFragment.A0B(messageReactionsOverlayFragment, false);
            InterfaceC21950Ad9 interfaceC21950Ad9 = messageReactionsOverlayFragment.A03;
            if (interfaceC21950Ad9 != null && interfaceC21950Ad9.CEl(menuDialogItem, obj)) {
                return true;
            }
        }
        return z;
    }
}
