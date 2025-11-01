package p000X;

import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class P5T extends C50923Oh5 {
    public long creationTime;
    public long eventId;
    public boolean isLocallyCached;
    public String loapStreamId;
    public int loapStreamType;
    public Map metadata;
    public String parentSource;
    public String severity;
    public String source;
    public long traceId;
    public String videoId;

    public P5T(C116525do c116525do, EnumC132206Jy enumC132206Jy, String str, String str2, String str3, int i, int i2, long j, long j2, boolean z) {
        super(enumC132206Jy);
        this.videoId = c116525do.A05;
        this.traceId = c116525do.A06[i].A01;
        this.source = str;
        this.parentSource = str2;
        this.severity = c116525do.A03;
        this.eventId = j;
        this.loapStreamId = str3;
        this.loapStreamType = i2;
        this.creationTime = j2;
        this.metadata = null;
        this.isLocallyCached = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
