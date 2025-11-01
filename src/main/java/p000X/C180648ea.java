package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.8ea */
/* loaded from: classes5.dex */
public final class C180648ea implements InterfaceC165357np {
    public final AtomicReference A01 = new AtomicReference();
    public final AtomicReference A02 = new AtomicReference();
    public final AtomicBoolean A00 = new AtomicBoolean(false);

    @Override // p000X.InterfaceC164797mm
    public void ANO(MessageDeepLinkInfo messageDeepLinkInfo, String str, boolean z) {
        C83323tg c83323tg = (C83323tg) this.A01.get();
        if (c83323tg != null) {
            c83323tg.A0A(messageDeepLinkInfo);
        }
    }

    @Override // p000X.InterfaceC164797mm
    public void BeK(String str) {
        C83323tg c83323tg = (C83323tg) this.A01.get();
        if (c83323tg != null) {
            C83323tg.A00(c83323tg).A00((C2S9) C273418w.A0D(c83323tg.A06), c83323tg.A0J, new ACU(c83323tg, C18N.A0f(), true), (C5OS) c83323tg.A0R.get(), true);
        }
    }

    @Override // p000X.InterfaceC164797mm
    public void BeL(String str) {
        C83323tg c83323tg = (C83323tg) this.A01.get();
        if (c83323tg != null) {
            c83323tg.A09(20, str);
        }
    }

    @Override // p000X.InterfaceC164797mm
    public void BeM(String str, int i) {
        String strA00 = AbstractC93724aA.A00(1683);
        C83323tg c83323tg = (C83323tg) this.A01.get();
        if (c83323tg != null) {
            c83323tg.A09(i, strA00);
        }
    }

    @Override // p000X.InterfaceC164797mm
    public void CZl(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        ((C30401Np) C1C7.A02(null, fbUserSession, 16581)).A05(EnumC96444fR.THREAD_VIEW);
    }

    @Override // p000X.InterfaceC164797mm
    public void Ca7(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        ((C30401Np) C1C7.A02(null, fbUserSession, 16581)).A04(EnumC96444fR.THREAD_VIEW);
    }

    @Override // p000X.InterfaceC165357np
    public void D41(int i) {
        C83323tg c83323tg = (C83323tg) this.A01.get();
        if (c83323tg != null) {
            synchronized (c83323tg) {
                c83323tg.A0P.set(Math.max(20, i));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x010c A[Catch: all -> 0x01a3, TryCatch #0 {, blocks: (B:176:0x009f, B:177:0x00a5, B:179:0x00ab, B:181:0x00b6, B:183:0x00bb, B:186:0x00c9, B:191:0x00d9, B:193:0x0102, B:194:0x0105, B:196:0x010c, B:198:0x0112, B:199:0x0116, B:203:0x0123, B:204:0x0127, B:206:0x0144, B:205:0x013e), top: B:247:0x009f, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x013e A[Catch: all -> 0x01a3, TryCatch #0 {, blocks: (B:176:0x009f, B:177:0x00a5, B:179:0x00ab, B:181:0x00b6, B:183:0x00bb, B:186:0x00c9, B:191:0x00d9, B:193:0x0102, B:194:0x0105, B:196:0x010c, B:198:0x0112, B:199:0x0116, B:203:0x0123, B:204:0x0127, B:206:0x0144, B:205:0x013e), top: B:247:0x009f, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x019e A[Catch: all -> 0x01a9, TRY_LEAVE, TryCatch #3 {, blocks: (B:153:0x0055, B:155:0x0061, B:157:0x0067, B:166:0x0082, B:158:0x006e, B:160:0x0072, B:162:0x007a, B:164:0x0080, B:173:0x009c, B:235:0x01a8, B:174:0x009d, B:224:0x0195, B:225:0x0196, B:227:0x019e), top: B:251:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.InterfaceC165357np
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DDy(FbUserSession fbUserSession, ThreadKey threadKey, C180658ec c180658ec, MessageDeepLinkInfo messageDeepLinkInfo, String str) {
        C83323tg c83323tgA00;
        Object next;
        List list;
        C60P c60p;
        C83323tg c83323tgA01;
        AtomicReference atomicReference = this.A01;
        if (atomicReference.get() != null) {
            throw AnonymousClass001.A0L(C18M.A00(674));
        }
        C83313tf c83313tf = (C83313tf) C1C7.A02(null, fbUserSession, 67236);
        synchronized (c83313tf) {
            synchronized (c83313tf) {
                c83323tgA00 = C83313tf.A00(threadKey, c83313tf);
            }
            atomicReference.set(c83323tgA00);
            C9HL c9hl = new C9HL(c180658ec, !this.A00.get() ? C0RG.A01 : C0RG.A00);
            this.A02.set(c9hl);
            synchronized (c83313tf) {
                C24750yX.A0G(c83323tgA00, 0);
                Integer num = c9hl.A01;
                C83323tg c83323tgA012 = C83313tf.A01(c83313tf, num);
                if (c83323tgA012 != null) {
                    if (c83323tgA012.equals(c83323tgA00)) {
                        C18960nH.A0E("MsysThreadViewQuerySubscriberCache", "Active query subscriber already subscribed");
                    } else {
                        C83313tf.A02(c83323tgA012.A07(num), c83323tgA012, c83313tf, false);
                    }
                }
                Integer num2 = C0RG.A01;
                if (num == num2 && (c83323tgA01 = C83313tf.A01(c83313tf, C0RG.A00)) != null && !c83323tgA01.equals(c83323tgA00)) {
                    synchronized (c83323tgA01) {
                        try {
                            C5OS c5os = (C5OS) c83323tgA01.A0R.get();
                            if (c5os != null) {
                                c5os.A03(0);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                synchronized (c83323tgA00) {
                    try {
                        synchronized (c83323tgA00) {
                            List list2 = c83323tgA00.A0N;
                            Iterator it = list2.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                } else {
                                    next = it.next();
                                    if (((C9HL) next).A01 == num) {
                                        break;
                                    }
                                }
                            }
                            C9HL c9hl2 = (C9HL) next;
                            if (c9hl2 != null) {
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("Same kind of listeners subscribed twice. surfaceType=");
                                sbA0k.append(num != null ? 1 - num.intValue() != 0 ? "NORMAL" : "TOP" : StrictModeDI.empty);
                                sbA0k.append(", sameInstance=");
                                sbA0k.append(c9hl.equals(c9hl2));
                                String string = sbA0k.toString();
                                C18960nH.A0E("MsysThreadViewQuerySubscriber", string);
                                C273418w.A06(c83323tgA00.A04).DBJ("MsysThreadViewSubscribedTwice", string, 1);
                                if (!c9hl2.equals(c9hl)) {
                                    list2.remove(c9hl2);
                                    if (list2.size() < 2) {
                                        throw AnonymousClass001.A0L("Too many thread view query subscribe listeners");
                                    }
                                    if (list2.isEmpty()) {
                                        list2.add(c9hl);
                                    } else {
                                        if (((C9HL) list2.get(0)).A01 == num) {
                                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                            sbA0k2.append("Listener for surface type ");
                                            sbA0k2.append(c9hl);
                                            throw AnonymousClass001.A0L(AnonymousClass001.A0e(".surfaceType is already subscribed", sbA0k2));
                                        }
                                        list2.add(num == num2 ? 0 : 1, c9hl);
                                    }
                                }
                            } else if (list2.size() < 2) {
                            }
                        }
                        list = c83313tf.A02;
                        if (!list.contains(c83323tgA00)) {
                            list.add(c83323tgA00);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                AtomicReference atomicReference2 = c83323tgA00.A0S;
                if (C24750yX.areEqual(atomicReference2.get(), messageDeepLinkInfo) && (c60p = (C60P) c83323tgA00.A0Q.get()) != null) {
                    C83323tg.A03(c83323tgA00, c60p, true);
                }
                AtomicReference atomicReference3 = c83323tgA00.A0R;
                if (atomicReference3.get() == null) {
                    atomicReference2.set(messageDeepLinkInfo);
                    c83323tgA00.A0O.set(true);
                    C83323tg.A01(c83323tgA00);
                } else {
                    if (!C24750yX.areEqual(atomicReference2.get(), messageDeepLinkInfo)) {
                        if (messageDeepLinkInfo != null) {
                            c83323tgA00.A0A(messageDeepLinkInfo);
                        } else {
                            c83323tgA00.A08();
                        }
                    }
                    C5OS c5os2 = (C5OS) atomicReference3.get();
                    if (c5os2 != null) {
                        c5os2.A03(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                    }
                }
                list = c83313tf.A02;
                if (!list.contains(c83323tgA00)) {
                }
            }
            return;
        }
        if (c83323tgA00 == null) {
            c83313tf.A01.A00.get();
            c83323tgA00 = new C83323tg(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, c83313tf.A00, threadKey);
        }
        atomicReference.set(c83323tgA00);
        C9HL c9hl3 = new C9HL(c180658ec, !this.A00.get() ? C0RG.A01 : C0RG.A00);
        this.A02.set(c9hl3);
        synchronized (c83313tf) {
        }
    }

    @Override // p000X.InterfaceC164797mm
    public void DH9(String str) {
        C83323tg c83323tg = (C83323tg) this.A01.get();
        if (c83323tg != null) {
            c83323tg.A08();
        }
    }

    @Override // p000X.InterfaceC165357np
    public void DHF(FbUserSession fbUserSession) {
        AtomicReference atomicReference = this.A01;
        if (atomicReference.get() == null) {
            throw AnonymousClass001.A0L("Not subscribed");
        }
        AtomicReference atomicReference2 = this.A02;
        if (atomicReference2.get() == null) {
            throw AnonymousClass001.A0L("No Listener");
        }
        C83323tg c83323tg = (C83323tg) atomicReference.getAndSet(null);
        C9HL c9hl = (C9HL) atomicReference2.getAndSet(null);
        C83313tf c83313tf = (C83313tf) C1C7.A02(null, fbUserSession, 67236);
        if (c83323tg == null) {
            C24750yX.A0F(c83323tg);
        }
        if (c9hl == null) {
            C24750yX.A0F(c9hl);
        }
        C24750yX.A0G(c83323tg, 0);
        C24750yX.A0G(c9hl, 1);
        C83313tf.A02(c9hl, c83323tg, c83313tf, true);
    }
}
