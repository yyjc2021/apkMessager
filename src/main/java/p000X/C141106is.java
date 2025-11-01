package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* renamed from: X.6is, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C141106is {
    public final /* synthetic */ C30607EVz A00;

    public C141106is(C30607EVz c30607EVz) {
        this.A00 = c30607EVz;
    }

    public void A00(ThreadKey threadKey) {
        ThreadSummary threadSummary;
        C30607EVz c30607EVz = this.A00;
        NavigationTrigger navigationTrigger = C30607EVz.A1A;
        if (!Objects.equal(threadKey, c30607EVz.A0I)) {
            ThreadKey threadKey2 = c30607EVz.A0I;
            String strA0y = threadKey2 != null ? threadKey2.A0y() : null;
            String strA0y2 = threadKey.A0y();
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("omni_picker_thread_key_id", strA0y);
            mapA0w.put("composer_thread_key_id", strA0y2);
            C18N.A0I(c30607EVz.A0u).DBI("omnipicker_threadkey_mismatch", AbstractC93744aC.A0u("There is a mismatch between composer and omnipicker thread keys ", mapA0w));
        }
        ((C35261ff) C272118f.A01(16661)).A01(ThreadKey.A0q(threadKey) ? "android_omnipicker_send_one_to_one" : "android_omnipicker_send_group");
        C0M4 c0m4 = c30607EVz.A08;
        if (c0m4 != null && threadKey.A04 == -1 && ((threadKey.A11() && (threadSummary = c30607EVz.A0J) != null && threadSummary.A2V) || (threadKey.A1U() && C18N.A1X(C1CO.A04(c0m4), 72340615203264116L)))) {
            ArrayList arrayListA0v = AnonymousClass001.A0v(c30607EVz.A0S);
            arrayListA0v.add(c30607EVz.A0R);
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0v);
            long jA0x = threadKey.A0x();
            FOW fow = FOW.A0L;
            ((C78643l3) c30607EVz.A08.get()).A06(fow, FO5.OMNIPICKER_SHEET, FNk.COMPLETE_GROUP_CREATION, null, immutableListCopyOf, null);
            ((C78643l3) c30607EVz.A08.get()).A03(AbstractC77253iK.A00(threadKey), fow, immutableListCopyOf, null, jA0x);
            ((C78643l3) c30607EVz.A08.get()).A04(fow, jA0x);
        }
        if (ThreadKey.A0t(threadKey)) {
            if (c30607EVz.A0U != C0RG.A0C) {
                C30607EVz.A0K(c30607EVz, C0RG.A01);
            }
            GHX.A00(EnumC32434FKb.A03, (GHX) c30607EVz.A0s.get(), threadKey, C0RG.A00, c30607EVz.A0S.size() + 1, threadKey.A03);
        } else {
            C30607EVz.A0K(c30607EVz, C0RG.A0C);
        }
        HRH hrh = c30607EVz.A0N;
        if (hrh != null) {
            hrh.D4d();
        }
    }
}
