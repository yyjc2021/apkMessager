package p000X;

import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.threadview.ThreadViewMessagesRecyclerView;

/* renamed from: X.7b4 */
/* loaded from: classes4.dex */
public final class C158017b4 {
    public static final void A00(C135996Ze c135996Ze, InterfaceC163737kw interfaceC163737kw) {
        UnopenedContentPillController unopenedContentPillController;
        int firstMessageCollectionPosition;
        C24750yX.A0G(interfaceC163737kw, 1);
        if (c135996Ze == null || (unopenedContentPillController = c135996Ze.A0E) == null || (firstMessageCollectionPosition = unopenedContentPillController.getFirstMessageCollectionPosition()) == Integer.MIN_VALUE) {
            return;
        }
        if (firstMessageCollectionPosition >= 0) {
            unopenedContentPillController.unopenedMessageLoadCompleted();
        } else if (!unopenedContentPillController.messageLoadRequested) {
            interfaceC163737kw.BeB((-firstMessageCollectionPosition) + 5);
            unopenedContentPillController.unopenedMessageLoadRequested();
        }
    }

    public static final void A01(InterfaceC165367nq interfaceC165367nq, int i) {
        C24750yX.A0G(interfaceC165367nq, 0);
        C134476Sv c134476Sv = (C134476Sv) interfaceC165367nq;
        ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView = c134476Sv.A0N;
        if (threadViewMessagesRecyclerView != null) {
            threadViewMessagesRecyclerView.A0t();
        }
        if (Math.abs((c134476Sv.A07.A1r() > i ? c134476Sv.A07.A1r() : c134476Sv.A07.A1t()) - i) > 40) {
            c134476Sv.A07.CuE(i, c134476Sv.A0N.getHeight() / 2);
            return;
        }
        ThreadViewMessagesRecyclerView threadViewMessagesRecyclerView2 = c134476Sv.A0N;
        if (threadViewMessagesRecyclerView2 != null) {
            threadViewMessagesRecyclerView2.A0z(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(C135996Ze c135996Ze, InterfaceC163737kw interfaceC163737kw, InterfaceC165367nq interfaceC165367nq) {
        C152537Bm c152537Bm;
        AbstractC93754aD.A1K(interfaceC165367nq, interfaceC163737kw);
        if (c135996Ze != null) {
            C136016Zg c136016Zg = c135996Ze.A0C;
            int iA00 = c136016Zg.A00;
            if (iA00 < 0) {
                iA00 = C136016Zg.A00(c136016Zg);
                c136016Zg.A00 = iA00;
                if (iA00 < 0) {
                    int size = c136016Zg.A01;
                    long j = c136016Zg.A02;
                    C134476Sv c134476Sv = (C134476Sv) c136016Zg.A0C;
                    int iA002 = C134476Sv.A00(c134476Sv);
                    while (true) {
                        iA002--;
                        if (-1 >= iA002) {
                            iA002 = C134476Sv.A00(c134476Sv) - 1;
                            break;
                        }
                        InterfaceC22329Ajq interfaceC22329AjqA01 = C134476Sv.A01(c134476Sv, iA002);
                        if ((interfaceC22329AjqA01 instanceof C181488gO) && ((C181488gO) interfaceC22329AjqA01).Auf() == j) {
                            break;
                        }
                    }
                    while (true) {
                        if (-1 < iA002) {
                            InterfaceC22329Ajq interfaceC22329AjqA012 = C134476Sv.A01(c134476Sv, iA002);
                            if (interfaceC22329AjqA012 instanceof C181488gO) {
                                size--;
                            } else if (interfaceC22329AjqA012 instanceof C1927196v) {
                                C1927196v c1927196v = (C1927196v) interfaceC22329AjqA012;
                                if (!c1927196v.A01) {
                                    c152537Bm = c1927196v.A00;
                                } else if (interfaceC22329AjqA012 instanceof AEF) {
                                    AEF aef = (AEF) interfaceC22329AjqA012;
                                    if (!aef.A03) {
                                        c152537Bm = aef.A02;
                                    }
                                }
                                size -= c152537Bm.A00.size();
                            }
                            if (size <= 0) {
                                break;
                            } else {
                                iA002--;
                            }
                        } else {
                            iA00 = -size;
                            if (size > 0) {
                                if (iA00 == Integer.MIN_VALUE) {
                                    return;
                                }
                                if (iA00 < 0) {
                                    if (!c136016Zg.A07) {
                                        interfaceC163737kw.BeB((-iA00) + 5);
                                        c136016Zg.A07 = true;
                                        C136016Zg.A02(c136016Zg);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                    }
                    iA00 = 0;
                }
            }
            A01(interfaceC165367nq, iA00);
            c136016Zg.A07 = false;
            C136016Zg.A01(c136016Zg);
        }
    }
}
