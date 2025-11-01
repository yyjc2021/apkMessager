package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.composer.attachmentpreview.events.RemoveAttachmentEvent;
import com.facebook.xapp.messaging.composer.text.event.TextFieldExpandEvent;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public abstract class A65 {
    public static final String A01 = C24750yX.A03(PiB.A0E);
    public static final C273418w A00 = C273318u.A00(69377);

    public static final LinkedHashMap A00(ThreadKey threadKey, Integer num, String str, boolean z) {
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (str != null && num != null) {
            linkedHashMapA10.put(C5W8.A00, new C186378pt(str, num.intValue(), 0));
        }
        if (z) {
            linkedHashMapA10.put(C5W9.A00, new C186368ps(A01, 0));
        }
        C5WS c5ws = C5WS.A00;
        boolean zA15 = threadKey.A15();
        C154437Jg c154437Jg = new C154437Jg();
        c154437Jg.A02 = z;
        c154437Jg.A03 = zA15;
        c154437Jg.A01 = null;
        c154437Jg.A04 = false;
        c154437Jg.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        linkedHashMapA10.put(c5ws, c154437Jg);
        return linkedHashMapA10;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0022 A[EDGE_INSN: B:64:0x0022->B:12:0x0022 BREAK  A[LOOP:0: B:16:0x004b->B:66:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(FbUserSession fbUserSession, C113775Vj c113775Vj, C137236bs c137236bs, C8AN c8an, InterfaceC36410HRk interfaceC36410HRk, List list, Map map, Function1 function1, int i, boolean z) throws ExecutionException, InterruptedException, TimeoutException {
        boolean z2;
        Iterator it;
        A1J a1j = (A1J) C272118f.A01(69379);
        if (function1 != null) {
            boolean z3 = list instanceof Collection;
            if (z3 && list.isEmpty()) {
                z2 = false;
                if (z3) {
                    it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                        }
                    }
                }
            } else {
                Iterator it2 = list.iterator();
                loop4: while (it2.hasNext()) {
                    List list2 = (List) ((BTL) it2.next()).A02;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator it3 = list2.iterator();
                        while (it3.hasNext()) {
                            if (AbstractC93734aB.A0q(it3).A0Q == EnumC113715Vc.A04) {
                                z2 = true;
                                break loop4;
                            }
                        }
                    }
                }
                z2 = false;
                if (z3 || !list.isEmpty()) {
                    it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (A04((BTL) it.next())) {
                            if (z && (!z3 || !list.isEmpty())) {
                                Iterator it4 = list.iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        break;
                                    }
                                    if (A04((BTL) it4.next())) {
                                        if (!z3 || !list.isEmpty()) {
                                            Iterator it5 = list.iterator();
                                            loop2: while (it5.hasNext()) {
                                                List list3 = (List) ((BTL) it5.next()).A02;
                                                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                                    Iterator it6 = list3.iterator();
                                                    while (it6.hasNext()) {
                                                        MediaResource mediaResourceA0q = AbstractC93734aB.A0q(it6);
                                                        if (mediaResourceA0q.A0R != C5VO.A0G || mediaResourceA0q.A0Q == EnumC113715Vc.A04) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    AbstractC165617oR.A1Z(function1, z2);
                }
            }
        }
        a1j.A01(fbUserSession, c113775Vj, c137236bs, c8an, C80L.A02, AbstractC147366u7.A00(C0RG.A04), list, map, new C22611AoV(interfaceC36410HRk, 29), i);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(MediaResource mediaResource, C70x c70x, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, List list) {
        Integer num;
        OL9 ol9;
        Uri uri;
        C24750yX.A0G(list, 1);
        if (mediaResource != null) {
            LinkedHashMap linkedHashMap = c70x.A01;
            Uri uri2 = mediaResource.A0G;
            if (linkedHashMap.containsKey(uri2)) {
                num = c70x.A00;
                ol9 = new OL9(num);
                Iterator itA10 = AnonymousClass001.A10(linkedHashMap);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    Object key = entryA13.getKey();
                    Object value = entryA13.getValue();
                    if (C24750yX.areEqual(key, uri2)) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            MediaResource mediaResourceA0q = AbstractC93734aB.A0q(it);
                            ol9.put(mediaResourceA0q.A0G, mediaResourceA0q);
                        }
                    } else {
                        ol9.put(key, value);
                    }
                }
            } else {
                num = c70x.A00;
                ol9 = new OL9(num);
                ol9.putAll(c70x.A01);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    MediaResource mediaResourceA0q2 = AbstractC93734aB.A0q(it2);
                    ol9.put(mediaResourceA0q2.A0G, mediaResourceA0q2);
                }
            }
        }
        List listA0m = AbstractC12100Xa.A0m(ol9.evictedList);
        ol9.evictedList.clear();
        interfaceC1518978u.Cvj(new C70x(num, ol9));
        AbstractC167517se.A02(c137236bs, TextFieldExpandEvent.A00);
        if (mediaResource != null && (uri = mediaResource.A0G) != null) {
            if ((list instanceof Collection) && list.isEmpty()) {
                AbstractC167517se.A02(c137236bs, new RemoveAttachmentEvent(uri));
            } else {
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    if (C24750yX.areEqual(AbstractC93734aB.A0q(it3).A0G, uri)) {
                        break;
                    }
                }
                AbstractC167517se.A02(c137236bs, new RemoveAttachmentEvent(uri));
            }
        }
        Iterator it4 = listA0m.iterator();
        while (it4.hasNext()) {
            AbstractC167517se.A02(c137236bs, new RemoveAttachmentEvent(AbstractC93734aB.A0q(it4).A0G));
        }
    }

    public static final void A03(C137236bs c137236bs, CharSequence charSequence, List list, Map map) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        long jNowNanos = AwakeTimeSinceBootClock.INSTANCE.nowNanos();
        C2N6.A07(list, "blockedByOtids");
        HashSet hashSetA0e = AbstractC93764aE.A0e("blockedByOtids", hashSetA0x, hashSetA0x);
        C2N6.A07(map, "messageMetadataMap");
        if (!hashSetA0e.contains("messageMetadataMap")) {
            hashSetA0e = C18N.A0y(hashSetA0e);
            hashSetA0e.add("messageMetadataMap");
        }
        AbstractC167517se.A02(c137236bs, new C74n(charSequence, null, list, map, hashSetA0e, jNowNanos));
    }

    public static final boolean A04(BTL btl) {
        List list = (List) btl.A02;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC93734aB.A0q(it).A0R != C5VO.A0G) {
                    return true;
                }
            }
        }
        return false;
    }
}
