package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.GtT, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35504GtT implements HR6, HQI {
    public final H21 A00;

    public C35504GtT(H21 h21) {
        Preconditions.checkNotNull(h21);
        this.A00 = h21;
        Preconditions.checkNotNull(h21.messageMetadata);
        Preconditions.checkNotNull(h21.bakedView);
    }

    @Override // p000X.HR6
    public List AZq() {
        H5F h5f = this.A00.bakedView.attachment;
        return h5f == null ? AnonymousClass001.A0t() : AbstractC29301Ir.A03(h5f);
    }

    @Override // p000X.HR6
    public String Ac1() {
        return this.A00.bakedView.body;
    }

    @Override // p000X.HR6
    public Map AiT() {
        return ImmutableMap.m424of((Object) "story_type", (Object) this.A00.messageMetadata.storyType);
    }

    @Override // p000X.HR6
    public HR9 AzY() {
        C35854H4s c35854H4s = this.A00.messageMetadata;
        C35506GtV c35506GtV = new C35506GtV();
        c35506GtV.A00 = c35854H4s;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c35506GtV;
    }

    @Override // p000X.HR6
    public String Azo() {
        return this.A00.messageMetadata.messageSource;
    }

    @Override // p000X.HQI
    public Long B16() {
        return this.A00.messageMetadata.actorFbid;
    }

    @Override // p000X.HQI
    public HR6 B1m() {
        return this;
    }

    @Override // p000X.HR6
    public Long BFj() {
        return this.A00.bakedView.stickerId;
    }

    @Override // p000X.HQI
    public Long BIq() {
        return this.A00.messageMetadata.threadFbid;
    }

    @Override // p000X.HR6
    public EnumC182298hz BLI() {
        return this.A00.messageMetadata.ttl;
    }

    @Override // p000X.HR6
    public String BM1() {
        return null;
    }
}
