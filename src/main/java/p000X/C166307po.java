package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnDataFetchRenderStart;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered;
import java.util.List;

/* renamed from: X.7po, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C166307po implements InterfaceC30531Og {
    public long A00;
    public long A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C143916ny A06;
    public final C0K4 A07;
    public final C0K4 A08;

    public C166307po(Context context, InterfaceC22187AhG interfaceC22187AhG) {
        C24750yX.A0G(context, 1);
        this.A05 = C273318u.A01(context, 65552);
        this.A06 = interfaceC22187AhG.B4o();
        Integer num = C0RG.A01;
        this.A08 = AnonymousClass016.A00(num, new C186528qB(interfaceC22187AhG, 6));
        this.A07 = AnonymousClass016.A00(num, new C186528qB(interfaceC22187AhG, 5));
        this.A02 = C273518x.A00(147528);
        this.A04 = C273518x.A00(16424);
        this.A03 = C273318u.A01(context, 67050);
        this.A00 = -1L;
        this.A01 = -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0068 A[ADDED_TO_REGION, EDGE_INSN: B:63:0x0068->B:22:0x0068 BREAK  A[LOOP:0: B:28:0x0075->B:48:0x00d5], REMOVE, SYNTHETIC] */
    @Override // p000X.InterfaceC30531Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        List list;
        FbUserSession fbUserSessionA06;
        C09710Mg c09710Mg;
        int i;
        int i2;
        Integer num;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        int iHashCode = str.hashCode();
        if (iHashCode != -798010397) {
            if (iHashCode != 540395578) {
                if (iHashCode == 2077481310 && str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered")) {
                    OnInitialMessagesRendered onInitialMessagesRendered = (OnInitialMessagesRendered) interfaceC872644c;
                    C24750yX.A0G(onInitialMessagesRendered, 0);
                    ((C1CI) this.A04.A00.get()).A00();
                    list = onInitialMessagesRendered.A00;
                    FbUserSession fbUserSession = C19p.A07;
                    fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) this.A05.A00.get());
                    c09710Mg = AbstractC16250gj.A1J(list);
                    i = c09710Mg.A00;
                    if (i >= 0 || i >= list.size() || (i2 = c09710Mg.A01) < 0 || i2 >= list.size()) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Indices range must be within list bounds.  Index range: ");
                        sbA0k.append(c09710Mg);
                        sbA0k.append(", list size: ");
                        throw AnonymousClass001.A0L(AbstractC93734aB.A1A(sbA0k, list.size()));
                    }
                    long jMax = this.A00;
                    int i3 = c09710Mg.A02;
                    if (i3 <= 0 ? !(i3 >= 0 || i2 > i) : i <= i2) {
                        while (true) {
                            InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) list.get(i);
                            long j = ((AbstractC187088rA) interfaceC164647mX).A02;
                            jMax = Math.max(jMax, j);
                            if (j < this.A01 || j < this.A00) {
                                num = C0RG.A01;
                                if (num.intValue() != 1 || i == i2) {
                                    break;
                                } else {
                                    i += i3;
                                }
                            } else {
                                EnumC171507zT enumC171507zTAl6 = ((InterfaceC22065Af1) this.A08.getValue()).Al6(interfaceC164647mX);
                                if (enumC171507zTAl6 != null) {
                                    boolean z = i == 0;
                                    if (enumC171507zTAl6 != EnumC171507zT.A08) {
                                        if (enumC171507zTAl6.ordinal() == 8) {
                                            z = !(interfaceC164647mX instanceof C142646ln);
                                        }
                                        if (z) {
                                            ((InterfaceC88614Az) C273418w.A0D(this.A02)).DDo(C0RG.A0C, C0RG.A00, new RunnableC21649AUv(fbUserSessionA06, interfaceC164647mX, this, enumC171507zTAl6), "playThreadViewParticleEffects");
                                            num = C0RG.A01;
                                            if (num.intValue() != 1) {
                                                break;
                                            }
                                            break;
                                            break;
                                        }
                                    }
                                }
                                num = C0RG.A00;
                                if (num.intValue() != 1) {
                                }
                            }
                        }
                    }
                    if (jMax > this.A00) {
                        this.A00 = jMax;
                        return;
                    }
                    return;
                }
            } else if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered")) {
                OnNewMessagesRendered onNewMessagesRendered = (OnNewMessagesRendered) interfaceC872644c;
                C24750yX.A0G(onNewMessagesRendered, 0);
                ((C1CI) this.A04.A00.get()).A00();
                list = onNewMessagesRendered.A00;
                FbUserSession fbUserSession2 = C19p.A07;
                fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) this.A05.A00.get());
                C24750yX.A0G(list, 0);
                c09710Mg = new C09710Mg(list.size() - 1, 0, -1);
                i = c09710Mg.A00;
                if (i >= 0) {
                }
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("Indices range must be within list bounds.  Index range: ");
                sbA0k2.append(c09710Mg);
                sbA0k2.append(", list size: ");
                throw AnonymousClass001.A0L(AbstractC93734aB.A1A(sbA0k2, list.size()));
            }
        } else if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnDataFetchRenderStart")) {
            OnDataFetchRenderStart onDataFetchRenderStart = (OnDataFetchRenderStart) interfaceC872644c;
            C24750yX.A0G(onDataFetchRenderStart, 0);
            ((C1CI) this.A04.A00.get()).A00();
            long jAvj = onDataFetchRenderStart.A00.Avj();
            if (jAvj >= this.A01) {
                this.A01 = jAvj;
                return;
            }
            return;
        }
        throw C18P.A0c(str);
    }
}
