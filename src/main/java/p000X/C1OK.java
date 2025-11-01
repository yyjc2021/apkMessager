package p000X;

import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.messaging.model.folders.FolderCounts;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.service.model.FetchThreadListResult;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableMap;
import java.util.List;

/* renamed from: X.1OK */
/* loaded from: classes2.dex */
public final class C1OK {
    public DataFetchDisposition A02;
    public EnumC28011By A04;
    public ThreadKey A05;
    public NotificationSetting A06;
    public ImmutableSet A0B;
    public ThreadsCollection A07 = ThreadsCollection.A03;
    public ImmutableList A09 = ImmutableList.m410of();
    public List A0C = ImmutableList.m410of();
    public ImmutableList A08 = ImmutableList.m410of();
    public FolderCounts A03 = FolderCounts.A03;
    public long A00 = -1;
    public long A01 = -1;
    public ImmutableMap A0A = RegularImmutableMap.A03;

    public void A00(FetchThreadListResult fetchThreadListResult) {
        this.A02 = fetchThreadListResult.A02;
        this.A04 = fetchThreadListResult.A04;
        this.A05 = fetchThreadListResult.A05;
        this.A07 = fetchThreadListResult.A07;
        this.A09 = fetchThreadListResult.A09;
        this.A0C = fetchThreadListResult.A0A;
        this.A08 = fetchThreadListResult.A08;
        this.A03 = fetchThreadListResult.A03;
        this.A06 = fetchThreadListResult.A06;
        this.A00 = fetchThreadListResult.A00;
        this.A01 = fetchThreadListResult.A01;
        this.A0B = fetchThreadListResult.A0C;
        this.A0A = fetchThreadListResult.A0B;
    }
}
