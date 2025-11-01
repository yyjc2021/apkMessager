package p000X;

import com.facebook.messaging.model.folders.FolderCounts;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import java.util.List;

/* renamed from: X.56B, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C56B {
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final C101094nn A06;
    public final EnumC28011By A07;
    public final ThreadKey A08;
    public long A00 = -1;
    public FolderCounts A01 = FolderCounts.A03;
    public final C55224Rco A05 = new C55224Rco(new C2NE());

    public C56B(C101094nn c101094nn, EnumC28011By enumC28011By, ThreadKey threadKey) {
        this.A07 = enumC28011By;
        this.A08 = threadKey;
        this.A06 = c101094nn;
    }

    private void A00(ThreadSummary threadSummary) {
        EnumC28011By enumC28011By;
        EnumC28011By enumC28011By2 = this.A07;
        if (enumC28011By2 != null && (enumC28011By = threadSummary.A0c) != EnumC28011By.A0E) {
            Preconditions.checkArgument(enumC28011By2.equals(enumC28011By), "cannot add/update thread in folder: %s, to cache folder: %s", enumC28011By, enumC28011By2);
        }
        ThreadKey threadKey = this.A08;
        if (threadKey != null) {
            ThreadKey threadKey2 = threadSummary.A0g;
            Preconditions.checkArgument(threadKey.equals(threadKey2), "cannot add/update thread with parent thread key: %s, to cache for parent thread key: %s", threadKey2, threadKey);
        }
    }

    public void A01() {
        this.A06.A01();
        this.A05.clear();
        this.A03 = false;
        this.A00 = -1L;
        this.A04 = false;
        this.A01 = FolderCounts.A03;
    }

    public void A02(ThreadSummary threadSummary) {
        this.A06.A01();
        A00(threadSummary);
        this.A05.put(threadSummary.A0i, threadSummary);
    }

    public void A03(ThreadSummary threadSummary) {
        C101094nn c101094nn = this.A06;
        c101094nn.A01();
        A00(threadSummary);
        ThreadKey threadKey = threadSummary.A0i;
        c101094nn.A01();
        C55224Rco c55224Rco = this.A05;
        List list = c55224Rco.A01;
        long j = list.isEmpty() ? -1L : ((ThreadSummary) list.get(AnonymousClass001.A05(list))).A0N;
        long j2 = threadSummary.A0N;
        if (j2 <= j) {
            if (j2 == j) {
                c101094nn.A01();
                if (c55224Rco.remove(threadKey) != 0) {
                    c55224Rco.put(threadKey, threadSummary);
                    return;
                }
                return;
            }
            if (!this.A02) {
                c101094nn.A01();
                c55224Rco.remove(threadKey);
                if (c55224Rco.isEmpty()) {
                    A01();
                    return;
                } else {
                    this.A02 = false;
                    this.A04 = false;
                    return;
                }
            }
        }
        A02(threadSummary);
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        EnumC28011By enumC28011By = this.A07;
        stringHelper.add("folder", enumC28011By != null ? enumC28011By.toString() : "none");
        stringHelper.add("includeFirst", this.A02);
        stringHelper.add("isLoaded", this.A03);
        stringHelper.add("upToDate", this.A04);
        stringHelper.add("lastFetchTimestamp", this.A00);
        stringHelper.add("threadKeys", this.A05.keySet());
        return stringHelper.toString();
    }
}
