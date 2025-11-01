package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.util.TriState;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnDataRendered;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: X.8go, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C181658go extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC141096ir A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22325Ajm A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6T9 A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6TK A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C134506Sy A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C134516Sz A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181628gl A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6ZV A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Capabilities A0A;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A0B;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A0C;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0D;

    public C181658go() {
        super("MessageListSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        boolean zBar;
        int i = c89744Gn.A01;
        if (i == -680621655) {
            C82803sj c82803sj = (C82803sj) obj;
            C181668gp c181668gp = (C181668gp) c82803sj.A01;
            C181668gp c181668gp2 = (C181668gp) c82803sj.A00;
            C24750yX.A0G(c181668gp, 2);
            C24750yX.A0G(c181668gp2, 3);
            zBar = (c181668gp.A01 == c181668gp2.A01 && c181668gp.A00 == c181668gp2.A00) ? c181668gp.A02.Bar(c181668gp2.A02) : false;
        } else {
            if (i == 239257522) {
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                C181668gp c181668gp3 = (C181668gp) ((C2QO) obj).A01;
                C181658go c181658go = (C181658go) c4aq;
                C6T9 c6t9 = c181658go.A04;
                C181628gl c181628gl = c181658go.A08;
                C6TK c6tk = c181658go.A05;
                InterfaceC187048r6 interfaceC187048r6 = c181658go.A01;
                Capabilities capabilities = c181658go.A0A;
                boolean z = c181658go.A0D;
                InterfaceC22325Ajm interfaceC22325Ajm = c181658go.A03;
                C6ZV c6zv = c181658go.A09;
                InterfaceC141096ir interfaceC141096ir = c181658go.A02;
                C24750yX.A0G(c41681s6, 0);
                C24750yX.A0G(c6t9, 1);
                C24750yX.A0G(c181628gl, 2);
                C24750yX.A0G(c6tk, 3);
                C24750yX.A0G(interfaceC187048r6, 4);
                C24750yX.A0G(capabilities, 5);
                C24750yX.A0G(interfaceC22325Ajm, 7);
                C24750yX.A0G(c181668gp3, 10);
                return c6t9.A03(interfaceC187048r6, interfaceC141096ir, interfaceC22325Ajm, c6tk, c181628gl, c181668gp3.A02, c6zv, capabilities, z);
            }
            if (i != 1171108835) {
                return null;
            }
            C2QD c2qd = (C2QD) obj;
            C181668gp c181668gp4 = (C181668gp) c2qd.A01;
            C181668gp c181668gp5 = (C181668gp) c2qd.A00;
            C24750yX.A0G(c181668gp4, 1);
            C24750yX.A0G(c181668gp5, 2);
            zBar = c181668gp4.A02.Bat(c181668gp5.A02);
        }
        return Boolean.valueOf(zBar);
    }

    @Override // p000X.AbstractC90174Ip
    public void A0X(C45201yg c45201yg, C44101wk c44101wk, int i, int i2, int i3, long j, boolean z, boolean z2) {
        C134516Sz c134516Sz = this.A07;
        C24750yX.A0G(c45201yg, 6);
        C24750yX.A0G(c134516Sz, 8);
        C6ZA c6za = c134516Sz.A00.A0M;
        if (c6za != null) {
            C6SR c6sr = c6za.A00;
            if (c6sr.A0g != null) {
                String string = (C2TH.A04(C6SR.A03(c6sr).A02) ? C2M9.A05 : c6sr.A0g.A06).toString();
                ArrayList arrayList = new ArrayList();
                ImmutableList immutableListA07 = c6sr.A0y.A07();
                int size = immutableListA07.size();
                for (int i4 = 0; i4 < size; i4++) {
                    InterfaceC22329Ajq interfaceC22329Ajq = (InterfaceC22329Ajq) immutableListA07.get(i4);
                    if (interfaceC22329Ajq instanceof C181488gO) {
                        arrayList.add(((C181488gO) interfaceC22329Ajq).A0M);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                C134476Sv c134476Sv = c6sr.A0y;
                int iA1r = c134476Sv.A07.A1r();
                int iA1t = c134476Sv.A07.A1t();
                ImmutableList immutableList = c134476Sv.A0Q;
                ImmutableList.Builder builder = ImmutableList.builder();
                builder.addAll(C134476Sv.A02(immutableList, 0, Math.min(iA1r, iA1t)));
                builder.addAll(C134476Sv.A02(immutableList, Math.max(iA1r, iA1t), immutableList.size() - 1));
                ImmutableList immutableListBuild = builder.build();
                int size2 = immutableListBuild.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    InterfaceC22329Ajq interfaceC22329Ajq2 = (InterfaceC22329Ajq) immutableListBuild.get(i5);
                    if (interfaceC22329Ajq2 instanceof C181488gO) {
                        arrayList2.add(((C181488gO) interfaceC22329Ajq2).A0M);
                    }
                }
                MessageListOnDataRendered messageListOnDataRendered = new MessageListOnDataRendered(Boolean.valueOf(c6sr.A1a), c6sr.A0g.A0z().hashCode(), AbstractC65382xf.A00(c45201yg, new C56248Ryx(5)));
                C140056gy c140056gyA00 = AbstractC141026ih.A00();
                EnumC40731qI enumC40731qI = c6sr.A1N;
                c140056gyA00.A07 = enumC40731qI != null ? enumC40731qI.name() : null;
                c140056gyA00.A0C = string;
                c140056gyA00.A0J = ((C182478iL) c6sr.A2k.get()).A01();
                c140056gyA00.A0H = arrayList;
                c140056gyA00.A0D = arrayList2;
                C25W.A01(c140056gyA00, messageListOnDataRendered);
            }
            c6sr.A1a = true;
            c6sr.A3S.CF5();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0c(C44101wk c44101wk) throws Resources.NotFoundException {
        C181138fg c181138fgA04;
        long j;
        String str;
        UserKey userKey;
        ImmutableList immutableList = this.A0C;
        C134506Sy c134506Sy = this.A06;
        C24750yX.A0G(c134506Sy, 2);
        C134476Sv c134476Sv = c134506Sy.A00;
        c134476Sv.A0Q = immutableList;
        ((C140826iL) c134476Sv.A0e.get()).A00 = c134476Sv.A0Q;
        ImmutableList immutableList2 = c134476Sv.A0Q;
        c134476Sv.hashCode();
        immutableList2.hashCode();
        immutableList2.size();
        C6ZA c6za = c134476Sv.A0M;
        if (c6za != null) {
            C6SR c6sr = c6za.A00;
            if (c6sr.A1D != null) {
                C6SR.A0e(c6sr);
            }
            MessagesCollection messagesCollection = C6SR.A03(c6sr).A01;
            if (c6sr.A0t != null && messagesCollection != null && messagesCollection.A04() != null && messagesCollection.A04().A1f != null) {
                C135996Ze c135996Ze = c6sr.A0t;
                Message messageA04 = messagesCollection.A04();
                if (messageA04 != null && (str = messageA04.A1f) != null) {
                    long j2 = c135996Ze.A00;
                    long j3 = messageA04.A05;
                    if (j2 < j3) {
                        boolean z = str.equals(c135996Ze.A03);
                        c135996Ze.A00 = j3;
                        c135996Ze.A03 = str;
                        if (c135996Ze.A01 != null) {
                            UserKey userKey2 = new UserKey(EnumC27841Bf.FACEBOOK, ((FbUserSessionImpl) c135996Ze.A06).A02);
                            ParticipantInfo participantInfo = messageA04.A0L;
                            boolean zEquals = userKey2.equals(participantInfo != null ? participantInfo.A0G : null);
                            ThreadKey threadKey = c135996Ze.A01;
                            if (threadKey != null && threadKey.A1L()) {
                                UnopenedContentPillController unopenedContentPillController = c135996Ze.A0E;
                                if (unopenedContentPillController != null) {
                                    unopenedContentPillController.onMessageReceived(messagesCollection, z, zEquals);
                                }
                                C136016Zg c136016Zg = c135996Ze.A0C;
                                ImmutableList immutableList3 = messagesCollection.A01;
                                if (immutableList3 != null) {
                                    C4GG c4ggA0e = C18N.A0e(immutableList3);
                                    boolean zAdd = false;
                                    while (c4ggA0e.hasNext()) {
                                        ParticipantInfo participantInfo2 = ((Message) c4ggA0e.next()).A0L;
                                        if (participantInfo2 != null && (userKey = participantInfo2.A0G) != null) {
                                            zAdd = c136016Zg.A0F.add(userKey);
                                        }
                                    }
                                    if (zAdd && c136016Zg.A0F.size() <= 3 && C136016Zg.A03(c136016Zg)) {
                                        C136016Zg.A02(c136016Zg);
                                    }
                                }
                                if (C136016Zg.A03(c136016Zg) && !z && !zEquals) {
                                    c136016Zg.A00 = C136016Zg.A00(c136016Zg);
                                }
                            }
                            if (!((C182088hX) c135996Ze.A07.A00.get()).A02(c135996Ze.A02)) {
                                C136036Zi c136036Zi = c135996Ze.A0B;
                                Message messageA042 = messagesCollection.A04();
                                c136036Zi.A03 = messageA042;
                                boolean zA0B = AbstractC182408iA.A0B(messageA042);
                                c136036Zi.A08 = zA0B;
                                if (c136036Zi.A06 == C0RG.A0C && c136036Zi.A0A && !zA0B) {
                                    c136036Zi.A06 = C0RG.A0N;
                                    C136036Zi.A00(null, c136036Zi);
                                } else if (!z && C136036Zi.A03(c136036Zi) && !zEquals) {
                                    if (c136036Zi.A01 != TriState.YES) {
                                        messageA042 = null;
                                    }
                                    C136036Zi.A00(messageA042, c136036Zi);
                                }
                            }
                        }
                    }
                }
                C135996Ze c135996Ze2 = c6sr.A0t;
                if (c135996Ze2.A0C.A07) {
                    ((C158017b4) c6sr.A2d.get()).A02(c6sr.A0t, c6sr.A0u, c6sr.A0y);
                } else if (c135996Ze2.A0B.A09) {
                    c6sr.A2d.get();
                    C134476Sv c134476Sv2 = c6sr.A0y;
                    C135996Ze c135996Ze3 = c6sr.A0t;
                    C24750yX.A0G(c134476Sv2, 0);
                    if (c135996Ze3 != null) {
                        c134476Sv2.A07.CuE(c134476Sv2.A0Q.size() - 1, c134476Sv2.A0N.getHeight() / 2);
                        C136036Zi c136036Zi2 = c135996Ze3.A0B;
                        c136036Zi2.A09 = false;
                        C136036Zi.A01(c136036Zi2);
                    }
                } else {
                    UnopenedContentPillController unopenedContentPillController2 = c135996Ze2.A0E;
                    if (unopenedContentPillController2 != null && unopenedContentPillController2.messageLoadRequested) {
                        c6sr.A2d.get();
                        C158017b4.A00(c6sr.A0t, c6sr.A0u);
                    }
                }
            }
            if (AbstractC879047q.A00(c6sr.A07)) {
                if (C6SR.A04(c6sr).A00 != -1) {
                    long j4 = C6SR.A04(c6sr).A00;
                    LinkedList linkedList = new LinkedList();
                    int size = immutableList.size();
                    while (true) {
                        size--;
                        if (size >= 0) {
                            Message messageB38 = ((InterfaceC163767kz) immutableList.get(size)).B38();
                            if (messageB38 != null && !((C181278g2) c6sr.A0R.get()).A00(messageB38)) {
                                if (messageB38.A05 <= j4) {
                                    break;
                                } else {
                                    linkedList.addFirst(messageB38);
                                }
                            }
                        } else {
                            break;
                        }
                    }
                    if (!linkedList.isEmpty()) {
                        C181138fg c181138fgA042 = C6SR.A04(c6sr);
                        Object last = linkedList.getLast();
                        AnonymousClass066.A00(last);
                        c181138fgA042.A00 = ((Message) last).A05;
                        Iterator it = linkedList.iterator();
                        while (it.hasNext()) {
                            C6SR.A04(c6sr).A0i((Message) it.next());
                        }
                    }
                } else {
                    int size2 = immutableList.size();
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            c181138fgA04 = C6SR.A04(c6sr);
                            j = 0;
                            break;
                        }
                        Message messageB382 = ((InterfaceC163767kz) immutableList.get(size2)).B38();
                        if (messageB382 != null && !((C181278g2) c6sr.A0R.get()).A00(messageB382)) {
                            c181138fgA04 = C6SR.A04(c6sr);
                            j = messageB382.A05;
                            break;
                        }
                    }
                    c181138fgA04.A00 = j;
                }
            }
            c134476Sv.A0N.invalidate();
        }
        if (c134476Sv.A0Y) {
            c134476Sv.A0N.postOnAnimationDelayed(c134476Sv.A0t, 250L);
        }
        c134476Sv.A0N.postOnAnimation(c134476Sv.A0s);
        c134476Sv.A0N.postOnAnimation(c134476Sv.A0r);
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        ImmutableList immutableList = this.A0B;
        C24750yX.A0G(c44101wk, 0);
        C45141yZ c45141yZ = new C45141yZ();
        C2Q0 c2q0 = new C2Q0();
        c2q0.A05 = immutableList;
        c2q0.A04 = true;
        c2q0.A07 = "items";
        C1GE c1ge = C1GE.A02;
        c2q0.A02 = AbstractC90174Ip.A05(c1ge, c44101wk, C181658go.class, "MessageListSection", null, 239257522);
        c2q0.A01 = AbstractC90174Ip.A05(c1ge, c44101wk, C181658go.class, "MessageListSection", null, 1171108835);
        c2q0.A00 = AbstractC90174Ip.A05(c1ge, c44101wk, C181658go.class, "MessageListSection", null, -680621655);
        c45141yZ.A00.add(c2q0);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C181658go c181658go = (C181658go) abstractC874845h;
                Capabilities capabilities = this.A0A;
                Capabilities capabilities2 = c181658go.A0A;
                if (capabilities != null) {
                    if (capabilities.equals(capabilities2)) {
                    }
                } else if (capabilities2 != null) {
                    return false;
                }
                C6ZV c6zv = this.A09;
                C6ZV c6zv2 = c181658go.A09;
                if (c6zv != null) {
                    if (!c6zv.equals(c6zv2)) {
                        return false;
                    }
                } else if (c6zv2 != null) {
                    return false;
                }
                InterfaceC141096ir interfaceC141096ir = this.A02;
                InterfaceC141096ir interfaceC141096ir2 = c181658go.A02;
                if (interfaceC141096ir != null) {
                    if (!interfaceC141096ir.equals(interfaceC141096ir2)) {
                        return false;
                    }
                } else if (interfaceC141096ir2 != null) {
                    return false;
                }
                C134506Sy c134506Sy = this.A06;
                C134506Sy c134506Sy2 = c181658go.A06;
                if (c134506Sy != null) {
                    if (!c134506Sy.equals(c134506Sy2)) {
                        return false;
                    }
                } else if (c134506Sy2 != null) {
                    return false;
                }
                C134516Sz c134516Sz = this.A07;
                C134516Sz c134516Sz2 = c181658go.A07;
                if (c134516Sz != null) {
                    if (!c134516Sz.equals(c134516Sz2)) {
                        return false;
                    }
                } else if (c134516Sz2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c181658go.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                C181628gl c181628gl = this.A08;
                C181628gl c181628gl2 = c181658go.A08;
                if (c181628gl != null) {
                    if (!c181628gl.equals(c181628gl2)) {
                        return false;
                    }
                } else if (c181628gl2 != null) {
                    return false;
                }
                InterfaceC22325Ajm interfaceC22325Ajm = this.A03;
                InterfaceC22325Ajm interfaceC22325Ajm2 = c181658go.A03;
                if (interfaceC22325Ajm != null) {
                    if (!interfaceC22325Ajm.equals(interfaceC22325Ajm2)) {
                        return false;
                    }
                } else if (interfaceC22325Ajm2 != null) {
                    return false;
                }
                if (this.A0D == c181658go.A0D) {
                    ImmutableList immutableList = this.A0B;
                    ImmutableList immutableList2 = c181658go.A0B;
                    if (immutableList != null) {
                        if (!immutableList.equals(immutableList2)) {
                            return false;
                        }
                    } else if (immutableList2 != null) {
                        return false;
                    }
                    ImmutableList immutableList3 = this.A0C;
                    ImmutableList immutableList4 = c181658go.A0C;
                    if (immutableList3 != null) {
                        if (!immutableList3.equals(immutableList4)) {
                            return false;
                        }
                    } else if (immutableList4 != null) {
                        return false;
                    }
                    C6TK c6tk = this.A05;
                    C6TK c6tk2 = c181658go.A05;
                    if (c6tk != null) {
                        if (!c6tk.equals(c6tk2)) {
                            return false;
                        }
                    } else if (c6tk2 != null) {
                        return false;
                    }
                    C6T9 c6t9 = this.A04;
                    C6T9 c6t92 = c181658go.A04;
                    if (c6t9 != null) {
                        if (!c6t9.equals(c6t92)) {
                            return false;
                        }
                    } else if (c6t92 != null) {
                        return false;
                    }
                    InterfaceC187048r6 interfaceC187048r6 = this.A01;
                    InterfaceC187048r6 interfaceC187048r62 = c181658go.A01;
                    if (interfaceC187048r6 != null) {
                        if (!interfaceC187048r6.equals(interfaceC187048r62)) {
                            return false;
                        }
                    } else if (interfaceC187048r62 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
