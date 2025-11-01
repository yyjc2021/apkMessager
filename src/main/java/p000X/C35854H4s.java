package p000X;

import com.facebook.profilo.provider.qpl.QplEventsProvider;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.H4s */
/* loaded from: classes7.dex */
public final class C35854H4s implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long actorFbid;
    public Long messageFbid;
    public String messageSource;
    public Long offlineThreadingId;
    public String storyType;
    public List tags;
    public Long threadFbid;
    public Long timestamp;
    public EnumC182298hz ttl;
    public static final C58942lE A06 = ECF.A0z("threadFbid", (byte) 10, 1);
    public static final C58942lE A01 = ECK.A0v("messageFbid", (byte) 10);
    public static final C58942lE A03 = ECK.A0w("offlineThreadingId", (byte) 10);
    public static final C58942lE A00 = ECH.A0X("actorFbid", (byte) 10);
    public static final C58942lE A07 = new C58942lE("timestamp", HIL.A00(37), (byte) 10, 5);
    public static final C58942lE A08 = ECF.A0z("ttl", (byte) 8, 6);
    public static final C58942lE A05 = ECF.A0z(QplEventsProvider.TAG_IDENTIFIER, (byte) 15, 7);
    public static final C58942lE A02 = new C58942lE("messageSource", HIL.A00(38), (byte) 11, 8);
    public static final C58942lE A04 = new C58942lE("storyType", HIL.A00(39), (byte) 11, 9);

    public static void A00(C35854H4s c35854H4s) {
        if (c35854H4s.threadFbid == null) {
            throw FEj.A02(c35854H4s, "Required field 'threadFbid' was not present! Struct: ");
        }
        if (c35854H4s.messageFbid == null) {
            throw FEj.A02(c35854H4s, "Required field 'messageFbid' was not present! Struct: ");
        }
        if (c35854H4s.offlineThreadingId == null) {
            throw FEj.A02(c35854H4s, "Required field 'offlineThreadingId' was not present! Struct: ");
        }
        if (c35854H4s.actorFbid == null) {
            throw FEj.A02(c35854H4s, "Required field 'actorFbid' was not present! Struct: ");
        }
        if (c35854H4s.timestamp == null) {
            throw FEj.A02(c35854H4s, "Required field 'timestamp' was not present! Struct: ");
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        A00(this);
        abstractC30253EFc.A0r();
        if (this.threadFbid != null) {
            abstractC30253EFc.A0y(A06);
            C18Q.A0T(abstractC30253EFc, this.threadFbid);
        }
        if (this.messageFbid != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.messageFbid);
        }
        if (this.offlineThreadingId != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.offlineThreadingId);
        }
        if (this.actorFbid != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.actorFbid);
        }
        if (this.timestamp != null) {
            abstractC30253EFc.A0y(A07);
            C18Q.A0T(abstractC30253EFc, this.timestamp);
        }
        if (this.ttl != null) {
            abstractC30253EFc.A0y(A08);
            EnumC182298hz enumC182298hz = this.ttl;
            abstractC30253EFc.A0w(enumC182298hz == null ? 0 : enumC182298hz.value);
        }
        if (this.tags != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0W(abstractC30253EFc, this.tags);
            Iterator it = this.tags.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        if (this.messageSource != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.messageSource);
        }
        if (this.storyType != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.storyType);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35854H4s) {
                    C35854H4s c35854H4s = (C35854H4s) obj;
                    Long l = this.threadFbid;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35854H4s.threadFbid;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.messageFbid;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = c35854H4s.messageFbid;
                        if (GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                            Long l5 = this.offlineThreadingId;
                            boolean zA1S3 = AnonymousClass001.A1S(l5);
                            Long l6 = c35854H4s.offlineThreadingId;
                            if (GTE.A0B(l5, l6, zA1S3, AnonymousClass001.A1S(l6))) {
                                Long l7 = this.actorFbid;
                                boolean zA1S4 = AnonymousClass001.A1S(l7);
                                Long l8 = c35854H4s.actorFbid;
                                if (GTE.A0B(l7, l8, zA1S4, AnonymousClass001.A1S(l8))) {
                                    Long l9 = this.timestamp;
                                    boolean zA1S5 = AnonymousClass001.A1S(l9);
                                    Long l10 = c35854H4s.timestamp;
                                    if (GTE.A0B(l9, l10, zA1S5, AnonymousClass001.A1S(l10))) {
                                        EnumC182298hz enumC182298hz = this.ttl;
                                        boolean zA1S6 = AnonymousClass001.A1S(enumC182298hz);
                                        EnumC182298hz enumC182298hz2 = c35854H4s.ttl;
                                        if (GTE.A06(enumC182298hz, enumC182298hz2, zA1S6, AnonymousClass001.A1S(enumC182298hz2))) {
                                            List list = this.tags;
                                            boolean zA1S7 = AnonymousClass001.A1S(list);
                                            List list2 = c35854H4s.tags;
                                            if (GTE.A0E(list, list2, zA1S7, AnonymousClass001.A1S(list2))) {
                                                String str = this.messageSource;
                                                boolean zA1S8 = AnonymousClass001.A1S(str);
                                                String str2 = c35854H4s.messageSource;
                                                if (GTE.A0D(str, str2, zA1S8, AnonymousClass001.A1S(str2))) {
                                                    String str3 = this.storyType;
                                                    boolean zA1S9 = AnonymousClass001.A1S(str3);
                                                    String str4 = c35854H4s.storyType;
                                                    if (!GTE.A0D(str3, str4, zA1S9, AnonymousClass001.A1S(str4))) {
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
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.threadFbid, this.messageFbid, this.offlineThreadingId, this.actorFbid, this.timestamp, this.ttl, this.tags, this.messageSource, this.storyType});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
