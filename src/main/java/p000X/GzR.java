package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class GzR implements InterfaceC09450Kv {
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008e, code lost:
    
        if (r2 == r1.getSerializable("broadcast_cause")) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0102, code lost:
    
        if (p000X.AbstractC34435GRu.A00(r10) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x015d, code lost:
    
        if (r1 != false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01a3, code lost:
    
        if (r0.A0i.A1L() != false) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0144  */
    @Override // p000X.InterfaceC09450Kv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        String str;
        boolean zA02;
        boolean zA01;
        G5N g5n;
        C2NS c2ns;
        C2NS c2ns2;
        String str2;
        Runnable runnable;
        int i;
        int iA00 = C0D8.A00(1614522130);
        String action = intent.getAction();
        if (action == null) {
            i = 316837766;
        } else if (C18M.A00(10).equals(action)) {
            C1BN.A0A();
            str = "calling_class";
            String stringExtra = intent.getStringExtra("calling_class");
            if (!"ThreadSummaryNicknameUpdater".equals(stringExtra) && !"NicknameHandlerImpl".equals(stringExtra)) {
                String stringExtra2 = intent.getStringExtra("calling_class");
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("multiple_thread_keys");
                if (!"CacheServiceHandler.handlePushedMessage".equals(stringExtra2) || !AbstractC34435GRu.A03(parcelableArrayListExtra)) {
                    if (!AbstractC34435GRu.A00(intent)) {
                        ArrayList parcelableArrayListExtra2 = intent.getParcelableArrayListExtra("multiple_thread_keys");
                        if (parcelableArrayListExtra2 != null && !parcelableArrayListExtra2.isEmpty()) {
                            EnumC114065Wr enumC114065Wr = EnumC114065Wr.THREAD_RENAME;
                            Bundle bundleExtra = intent.getBundleExtra("broadcast_extras");
                            if (bundleExtra != null) {
                                if (!bundleExtra.isEmpty()) {
                                }
                            }
                        }
                        ArrayList parcelableArrayListExtra3 = intent.getParcelableArrayListExtra("multiple_thread_keys");
                        if (parcelableArrayListExtra3 != null && !parcelableArrayListExtra3.isEmpty()) {
                            if (AbstractC34435GRu.A02(parcelableArrayListExtra3)) {
                                zA02 = true;
                                if (AbstractC34435GRu.A01(parcelableArrayListExtra3)) {
                                    zA01 = AbstractC34435GRu.A03(parcelableArrayListExtra3);
                                    if (zA02) {
                                        G5N g5n2 = (G5N) C273418w.A0D(AbstractC34435GRu.A00);
                                        g5n2.A01.A01(g5n2.A05, "contact_change_event");
                                    }
                                    if (zA01) {
                                        g5n = (G5N) C273418w.A0D(AbstractC34435GRu.A00);
                                        c2ns = g5n.A03;
                                        c2ns.A01(g5n.A06, "group_threads_change_event");
                                    }
                                    if (!zA02 && !zA01) {
                                    }
                                }
                            } else {
                                if (!(parcelableArrayListExtra3 instanceof Collection) || !parcelableArrayListExtra3.isEmpty()) {
                                    Iterator it = parcelableArrayListExtra3.iterator();
                                    while (it.hasNext()) {
                                        if (ThreadKey.A0q(ECF.A0m(it))) {
                                            zA02 = true;
                                            break;
                                        }
                                    }
                                }
                                zA02 = false;
                                if (AbstractC34435GRu.A01(parcelableArrayListExtra3)) {
                                }
                            }
                        }
                        intent.getStringExtra(str);
                    }
                    i = 1751440166;
                }
                G5N g5n3 = (G5N) C273418w.A0D(AbstractC34435GRu.A00);
                c2ns2 = g5n3.A02;
                str2 = "group_threads_change_event";
                runnable = g5n3.A06;
                c2ns2.A01(runnable, str2);
                i = 1751440166;
            }
            G5N g5n4 = (G5N) C273418w.A0D(AbstractC34435GRu.A00);
            c2ns2 = g5n4.A00;
            str2 = "contact_change_event";
            runnable = g5n4.A05;
            c2ns2.A01(runnable, str2);
            i = 1751440166;
        } else {
            if ("com.facebook.orca.ACTION_MULTIPLE_CONTACTS_UPDATED_FOR_UI".equals(action)) {
                C1BN.A0A();
            } else if (C18M.A00(9).equals(action)) {
                C1BN.A0A();
                str = "calling_class";
                String stringExtra3 = intent.getStringExtra("calling_class");
                ArrayList parcelableArrayListExtra4 = intent.getParcelableArrayListExtra("multiple_thread_keys");
                if (C101144ns.__redex_internal_original_name.equals(stringExtra3)) {
                    boolean z = AbstractC34435GRu.A03(parcelableArrayListExtra4);
                    boolean zEquals = C18M.A00(800).equals(stringExtra3);
                    if (zEquals) {
                        boolean z2 = AbstractC34435GRu.A02(parcelableArrayListExtra4);
                        if (!z && ((!C18M.A00(1149).equals(stringExtra3) && !zEquals) || !AbstractC34435GRu.A01(parcelableArrayListExtra4))) {
                        }
                        G5N g5n32 = (G5N) C273418w.A0D(AbstractC34435GRu.A00);
                        c2ns2 = g5n32.A02;
                        str2 = "group_threads_change_event";
                        runnable = g5n32.A06;
                        c2ns2.A01(runnable, str2);
                    }
                }
            } else if (C18M.A00(166).equals(action)) {
                C1BN.A0A();
                ThreadKey threadKey = (ThreadKey) intent.getParcelableExtra("optimistic_thread_key");
                if (threadKey != null) {
                    if (threadKey.A1U()) {
                        ThreadSummary threadSummary = (ThreadSummary) intent.getParcelableExtra(C18M.A00(2111));
                        if (threadSummary != null) {
                        }
                    }
                }
                str = "calling_class";
                intent.getStringExtra(str);
            } else if ("com.facebook.orca.ACTION_MULTIPLE_THREADS_CREATED_FOR_UI".equals(action)) {
                C1BN.A0A();
                str = "calling_class";
                String stringExtra4 = intent.getStringExtra("calling_class");
                ArrayList parcelableArrayListExtra5 = intent.getParcelableArrayListExtra("multiple_thread_keys");
                if (C18M.A00(1148).equals(stringExtra4) && parcelableArrayListExtra5 != null && !parcelableArrayListExtra5.isEmpty()) {
                    zA02 = AbstractC34435GRu.A02(parcelableArrayListExtra5);
                    zA01 = AbstractC34435GRu.A01(parcelableArrayListExtra5);
                    if (zA02) {
                        G5N g5n5 = (G5N) C273418w.A0D(AbstractC34435GRu.A00);
                        g5n5.A00.A01(g5n5.A05, "contact_change_event");
                    }
                    if (zA01) {
                        g5n = (G5N) C273418w.A0D(AbstractC34435GRu.A00);
                        c2ns = g5n.A02;
                        c2ns.A01(g5n.A06, "group_threads_change_event");
                    }
                    if (!zA02) {
                    }
                }
                intent.getStringExtra(str);
            }
            i = 1751440166;
        }
        C0D8.A01(i, iA00);
    }
}
