package p000X;

import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.EphemeralMediaData;
import com.facebook.messaging.model.attachment.EphemeralMediaState;
import com.facebook.messaging.model.attachment.EphemeralMediaType;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.InstantGameInfoProperties;
import com.facebook.messaging.model.messages.Message;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.6TM */
/* loaded from: classes4.dex */
public final class C6TM {
    public final C2A7 A04 = (C2A7) C272118f.A01(16759);
    public final C273418w A00 = C273518x.A00(16705);
    public final C273418w A02 = C273518x.A00(16691);
    public final C273418w A03 = C273318u.A00(68409);
    public final C273418w A01 = C273518x.A00(67989);

    /* JADX WARN: Code restructure failed: missing block: B:332:0x017c, code lost:
    
        if (((com.facebook.messaging.model.attachment.Attachment) r5.get(0)).A07 != null) goto L333;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x01ed, code lost:
    
        if (((p000X.AbstractC90794Lp) r7.A00.A00.get()).A0U() != false) goto L346;
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x02a8, code lost:
    
        if (((com.facebook.messaging.model.attachment.Attachment) r3.get(0)).A08 != null) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:415:0x02ac, code lost:
    
        return p000X.EnumC182458iJ.A0W;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:298:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EnumC182458iJ A00(InterfaceC22329Ajq interfaceC22329Ajq) {
        int size;
        C118265hN c118265hNBG0;
        ImmutableList immutableListBGY;
        ImageAttachmentData imageAttachmentData;
        C24750yX.A0G(interfaceC22329Ajq, 0);
        EnumC181448gJ enumC181448gJBBO = interfaceC22329Ajq.BBO();
        if (enumC181448gJBBO != null) {
            switch (enumC181448gJBBO.ordinal()) {
                case 0:
                    C181488gO c181488gO = (C181488gO) interfaceC22329Ajq;
                    Message message = c181488gO.A03;
                    if (C8ZG.A00(message) != null && !c181488gO.A06.A03()) {
                        return EnumC182458iJ.A09;
                    }
                    if (C2A7.A0W(message)) {
                        C24750yX.A0F(message);
                        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
                        if (genericAdminMessageInfo != null) {
                            GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = genericAdminMessageInfo.A03;
                            if (genericAdminMessageExtensibleData == null) {
                                genericAdminMessageExtensibleData = null;
                            }
                            InstantGameInfoProperties instantGameInfoProperties = (InstantGameInfoProperties) genericAdminMessageExtensibleData;
                            if (instantGameInfoProperties != null && C0RG.A01 == C7U6.A00(instantGameInfoProperties.A0B)) {
                                return EnumC182458iJ.A05;
                            }
                        }
                        return EnumC182458iJ.A0d;
                    }
                    if (C2A7.A0V(message)) {
                        return EnumC182458iJ.A08;
                    }
                    C2A7 c2a7 = this.A04;
                    GenericAdminMessageInfo genericAdminMessageInfo2 = message.A0D;
                    if (genericAdminMessageInfo2 == null || !ECE.A00(25).equals(genericAdminMessageInfo2.A09)) {
                        if (c2a7.A11(message)) {
                            if (C18N.A1X((InterfaceC88924Cq) C273418w.A0D(((C182898j8) C273418w.A0D(this.A03)).A00), 36312651410314615L)) {
                                if (genericAdminMessageInfo2 != null) {
                                    String strA00 = ECE.A00(326);
                                    String str = genericAdminMessageInfo2.A09;
                                    if (strA00.equals(str)) {
                                        return EnumC182458iJ.A06;
                                    }
                                    if (ECE.A00(328).equals(str)) {
                                        return EnumC182458iJ.A04;
                                    }
                                }
                            }
                        } else if (genericAdminMessageInfo2 != null) {
                            if (ECE.A00(7).equals(genericAdminMessageInfo2.A09)) {
                            }
                        }
                        if (!c2a7.A15(message) && C2A7.A0I(message)) {
                            return EnumC182458iJ.A03;
                        }
                        C0M4 c0m4 = this.A01.A00;
                        if (((C180888f7) c0m4.get()).A00() && C2A7.A0l(message)) {
                            return EnumC182458iJ.A0R;
                        }
                        if (C2A7.A0Q(message)) {
                            if (((C180888f7) c0m4.get()).A00()) {
                                if (C2A7.A0Q(message)) {
                                    ImmutableList immutableList = message.A10;
                                    EphemeralMediaData ephemeralMediaData = ((Attachment) immutableList.get(0)).A06;
                                    Preconditions.checkNotNull(ephemeralMediaData);
                                    if (EphemeralMediaState.PERMANENT.equals(ephemeralMediaData.A01)) {
                                        if (EphemeralMediaType.PHOTO.equals(ephemeralMediaData.A02)) {
                                            break;
                                        }
                                    }
                                }
                                if (C2A7.A0Q(message)) {
                                    ImmutableList immutableList2 = message.A10;
                                    EphemeralMediaData ephemeralMediaData2 = ((Attachment) immutableList2.get(0)).A06;
                                    Preconditions.checkNotNull(ephemeralMediaData2);
                                    if (EphemeralMediaState.PERMANENT.equals(ephemeralMediaData2.A01)) {
                                        if (EphemeralMediaType.VIDEO.equals(ephemeralMediaData2.A02)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            return EnumC182458iJ.A0m;
                        }
                        if (!C2A7.A0L(message)) {
                            boolean z = c181488gO.A0a;
                            List list = c181488gO.A0R;
                            if (list != null) {
                                size = list.size();
                                if (size > 0) {
                                    C0M4 c0m42 = this.A00.A00;
                                    if (!((AbstractC90794Lp) c0m42.get()).A0U() || ((AbstractC90794Lp) c0m42.get()).A0S() || z) {
                                    }
                                    return EnumC182458iJ.A0L;
                                }
                            } else {
                                size = 0;
                            }
                            if (size == 1 && (imageAttachmentData = (ImageAttachmentData) list.get(0)) != null && imageAttachmentData.A0H) {
                                return EnumC182458iJ.A0T;
                            }
                            if (!C2A7.A0v(message)) {
                                if (size != 0) {
                                    if (size != 1) {
                                        return EnumC182458iJ.A0S;
                                    }
                                    return EnumC182458iJ.A0O;
                                }
                                if (c181488gO.A01 != null) {
                                    return EnumC182458iJ.A0Q;
                                }
                                if (c181488gO.A02 != null) {
                                    break;
                                } else {
                                    if (!z && c181488gO.A04() && ((C40691qE) C273418w.A0D(this.A02)).A05(C18M.A00(436))) {
                                        if (((C41801sJ) C273418w.A0D(this.A00)).A01.contains(Long.valueOf(c181488gO.Auf()))) {
                                        }
                                    }
                                    InterfaceC22304AjR interfaceC22304AjR = message.A09;
                                    if (interfaceC22304AjR != null && (c118265hNBG0 = interfaceC22304AjR.BG0()) != null && (immutableListBGY = c118265hNBG0.BGY()) != null && immutableListBGY.contains(C6GL.A0M) && !immutableListBGY.contains(C6GL.A1L)) {
                                        return EnumC182458iJ.A0Z;
                                    }
                                    ImmutableList immutableList3 = message.A10;
                                    if (immutableList3 != null && !immutableList3.isEmpty() && ((Attachment) immutableList3.get(0)).A0C != null) {
                                        return EnumC182458iJ.A0Y;
                                    }
                                    if (interfaceC22304AjR != null) {
                                        if (!((AbstractC90794Lp) this.A00.A00.get()).A0U() || !C2A7.A0d(message)) {
                                            return EnumC182458iJ.A0X;
                                        }
                                    } else if (message.A1w == null) {
                                        String str2 = message.A0F().A00;
                                        if (str2 == null || str2.length() == 0) {
                                            return EnumC182458iJ.A0M;
                                        }
                                    }
                                }
                                return EnumC182458iJ.A0L;
                            }
                            return EnumC182458iJ.A0V;
                        }
                        return EnumC182458iJ.A0N;
                    }
                    return EnumC182458iJ.A07;
                case 1:
                    C8WP c8wp = (C8WP) interfaceC22329Ajq;
                    C24750yX.A0G(c8wp, 0);
                    return c8wp.A07 ? EnumC182458iJ.A0f : EnumC182458iJ.A0e;
                case 2:
                    return EnumC182458iJ.A0j;
                case 4:
                case 5:
                    return EnumC182458iJ.A0h;
                case 8:
                    return EnumC182458iJ.A0a;
                case 10:
                    return EnumC182458iJ.A0F;
                case 11:
                    return EnumC182458iJ.A0i;
                case 12:
                    return EnumC182458iJ.A0H;
                case 13:
                    return EnumC182458iJ.A0g;
                case 14:
                    return EnumC182458iJ.A0C;
                case 15:
                    return EnumC182458iJ.A0B;
                case 16:
                    return EnumC182458iJ.A0A;
                case 17:
                    return EnumC182458iJ.A0c;
                case 18:
                    return EnumC182458iJ.A0D;
                case 19:
                    return EnumC182458iJ.A0l;
                case 23:
                    return EnumC182458iJ.A0G;
                case 24:
                    return EnumC182458iJ.A0E;
            }
        }
        if (interfaceC22329Ajq instanceof C182448iI) {
            return ((C182448iI) interfaceC22329Ajq).A02;
        }
        C18960nH.A0C(C6TM.class, "Don't know how to get view type of %s", interfaceC22329Ajq.getClass().getSimpleName());
        return EnumC182458iJ.A0k;
    }
}
