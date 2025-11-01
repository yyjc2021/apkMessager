package p000X;

import android.net.Uri;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.9CM */
/* loaded from: classes5.dex */
public final class C9CM extends C45I {
    public final ThreadKey A00;
    public final /* synthetic */ C1738589w A01;

    public C9CM(ThreadKey threadKey, C1738589w c1738589w) {
        this.A01 = c1738589w;
        this.A00 = threadKey;
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x01db A[Catch: AWL -> 0x02ca, TryCatch #1 {AWL -> 0x02ca, blocks: (B:175:0x00a7, B:177:0x00b4, B:178:0x00bc, B:180:0x00f6, B:181:0x00fe, B:182:0x0101, B:183:0x010c, B:184:0x010d, B:186:0x0119, B:237:0x0298, B:238:0x02b4, B:187:0x0127, B:189:0x0133, B:191:0x0148, B:194:0x014f, B:211:0x01c6, B:212:0x01cf, B:214:0x01db, B:216:0x01ea, B:221:0x0202, B:222:0x0213, B:223:0x0223, B:224:0x023e, B:225:0x0247, B:197:0x0156, B:198:0x015e, B:200:0x016a, B:201:0x0187, B:203:0x0193, B:206:0x01a1, B:207:0x01b4, B:226:0x0250, B:227:0x0259, B:229:0x0261, B:232:0x0278, B:234:0x0290, B:236:0x0296, B:240:0x02bc), top: B:254:0x00a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0247 A[SYNTHETIC] */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        C209129wr c209129wr;
        Object obj2;
        HT4 ht4;
        HT4 ht4A0J;
        Message messageA0g;
        String strA0l;
        String strA0m;
        C5VS c5vsA00;
        AWL awl;
        String strA0n;
        String str;
        int intValue;
        TreeJNI treeJNIA0L;
        SharedMedia sharedMedia;
        ParticipantInfo participantInfoA00;
        String strA0n2;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        InterfaceC22113Afv interfaceC22113Afv = this.A01.A03;
        if (interfaceC22113Afv != null) {
            if (abstractC1519679d == null || (obj2 = abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J((ht4 = (HT4) obj2), C58462jc.class, -379606751, 1198424155)) == null || ht4.A0L(1913864075, C58462jc.class, 392532003) == null) {
                c209129wr = null;
            } else {
                HT4 ht42 = (HT4) ht4A0J.A0S(C58462jc.class, -1121199273);
                ThreadKey threadKey = this.A00;
                c209129wr = new C209129wr();
                c209129wr.A03 = ht42 != null ? ht42.A0t(-439748141) : null;
                String strA0t = ht42 != null ? ht42.A0t(-77796550) : null;
                c209129wr.A02 = strA0t;
                if (ht42 != null) {
                    boolean z = ht42.getBooleanValue(1547858418);
                    c209129wr.A05 = z;
                    c209129wr.A04 = (ht42 == null || !ht42.getBooleanValue(-1575811850) || strA0t == null) ? false : true;
                    TreeJNI treeJNIA0L2 = ht4.A0L(1913864075, C58462jc.class, 392532003);
                    c209129wr.A00 = treeJNIA0L2 != null ? treeJNIA0L2.getIntValue(94851343) : 0;
                    ImmutableList.Builder builder = ImmutableList.builder();
                    HT4 ht4A0J2 = C18N.A0J(ht4, C58462jc.class, -379606751, 1198424155);
                    if (ht4A0J2 != null) {
                        C4GG it = ht4A0J2.A0a(-1281319856, C58462jc.class).iterator();
                        while (it.hasNext()) {
                            C58462jc c58462jc = (C58462jc) it.next();
                            try {
                                HT4 ht4A0J3 = C18N.A0J(c58462jc, C58462jc.class, 1028554796, -2033567359);
                                messageA0g = null;
                                participantInfoA00 = null;
                                if (ht4A0J3 != null) {
                                    strA0l = ht4A0J3.A0l();
                                    strA0m = ht4A0J3.A0m();
                                } else {
                                    strA0l = null;
                                    strA0m = null;
                                }
                                MediaUploadResult mediaUploadResult = new MediaUploadResult(c58462jc.A0t(-1356246079));
                                c5vsA00 = C5VS.A00();
                                c5vsA00.A06(C5VT.A0Q);
                                c5vsA00.A0Z = new MediaResourceSendSource(C5VY.A03, C5VZ.A02);
                                c5vsA00.A0U = mediaUploadResult;
                                c5vsA00.A06 = c58462jc.getTimeValue(1932333101) * 1000;
                                c5vsA00.A0y = C18O.A0e();
                            } catch (AWL e) {
                                C18960nH.A0H("MediaResultPage", "Error parsing media node", e);
                            }
                            if (c58462jc.getTypeName() != null) {
                                String typeName = c58462jc.getTypeName();
                                switch (typeName.hashCode()) {
                                    case -1149440977:
                                        if (!typeName.equals(ECE.A00(342))) {
                                            awl = new AWL(AbstractC10760Rg.A0Z("Unsupported media node for type ", typeName));
                                            break;
                                        } else {
                                            c5vsA00.A07(C5VO.A04);
                                            c5vsA00.A03(SharedMedia.A01(c58462jc));
                                            sharedMedia = new SharedMedia(null, AbstractC93734aB.A0p(c5vsA00), strA0l, strA0m, "", "", 0, c58462jc.getBooleanValue(-2024077166));
                                            builder.add((Object) sharedMedia);
                                        }
                                    case -1142294092:
                                        if (!typeName.equals(ECE.A00(119))) {
                                            awl = new AWL(AbstractC10760Rg.A0Z("Unsupported media node for type ", typeName));
                                            break;
                                        } else {
                                            c5vsA00.A02();
                                            c5vsA00.A0F = SharedMedia.A02(c58462jc);
                                            HT4 ht4A0J4 = C18N.A0J(c58462jc, C58462jc.class, -386035406, -722081817);
                                            if (ht4A0J4 != null && (strA0n2 = ht4A0J4.A0n()) != null) {
                                                Uri uriA04 = null;
                                                try {
                                                    uriA04 = C0C4.A04(strA0n2);
                                                } catch (SecurityException | UnsupportedOperationException unused) {
                                                }
                                                if (uriA04 != null) {
                                                    c5vsA00.A0G = uriA04;
                                                    intValue = c58462jc.getIntValue(-912123998);
                                                    treeJNIA0L = c58462jc.A0L(1839623931, C58462jc.class, 43835305);
                                                    if (treeJNIA0L == null) {
                                                        awl = new AWL("Dimensions from this media are missing");
                                                        break;
                                                    } else {
                                                        c5vsA00.A04 = (int) treeJNIA0L.getDoubleValue(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                                                        TreeJNI treeJNIA0L3 = c58462jc.A0L(1839623931, C58462jc.class, 43835305);
                                                        if (treeJNIA0L3 == null) {
                                                            awl = new AWL("Dimensions from this media are missing");
                                                            break;
                                                        } else {
                                                            c5vsA00.A00 = (int) treeJNIA0L3.getDoubleValue(121);
                                                            String strA0t2 = c58462jc.A0t(-1690722221);
                                                            if (strA0t2 != null) {
                                                                if (strA0m != null) {
                                                                    C79113lz c79113lz = new C79113lz();
                                                                    c79113lz.A0A = C18N.A0a(strA0m);
                                                                    c79113lz.A0E = strA0l;
                                                                    participantInfoA00 = c79113lz.A00();
                                                                }
                                                                C5QF c5qf = new C5QF();
                                                                c5qf.A0D(strA0t2);
                                                                c5qf.A0L = participantInfoA00;
                                                                c5qf.A0V = threadKey;
                                                                messageA0g = AbstractC93734aB.A0g(c5qf);
                                                            } else {
                                                                strA0t2 = "";
                                                            }
                                                            sharedMedia = new SharedMedia(messageA0g, AbstractC93734aB.A0p(c5vsA00), strA0l, strA0m, strA0t2, "", intValue, c58462jc.getBooleanValue(-2024077166));
                                                            builder.add((Object) sharedMedia);
                                                        }
                                                    }
                                                }
                                            }
                                            awl = new AWL("Image URL from this image is missing or invalid");
                                            break;
                                        }
                                    case -1130404652:
                                        if (!typeName.equals(ECE.A00(344))) {
                                            awl = new AWL(AbstractC10760Rg.A0Z("Unsupported media node for type ", typeName));
                                            break;
                                        } else {
                                            c5vsA00.A07(C5VO.A0I);
                                            c5vsA00.A0F = SharedMedia.A02(c58462jc);
                                            c5vsA00.A03(SharedMedia.A01(c58462jc));
                                            c5vsA00.A08 = c58462jc.getIntValue(115581542);
                                            intValue = 0;
                                            treeJNIA0L = c58462jc.A0L(1839623931, C58462jc.class, 43835305);
                                            if (treeJNIA0L == null) {
                                            }
                                        }
                                        break;
                                    case -702610223:
                                        if (!typeName.equals(ECE.A00(341))) {
                                            awl = new AWL(AbstractC10760Rg.A0Z("Unsupported media node for type ", typeName));
                                            break;
                                        } else {
                                            if (c58462jc.A0L(-1421463617, C58462jc.class, -1365349382) == null) {
                                                if (c58462jc.A0L(1048796968, C58462jc.class, 1806971141) == null) {
                                                    awl = new AWL("Animated URL from this gif is missing");
                                                    break;
                                                } else {
                                                    str = "image/gif";
                                                }
                                            } else {
                                                str = "image/webp";
                                            }
                                            c5vsA00.A0x = str;
                                            c5vsA00.A02();
                                            c5vsA00.A0F = SharedMedia.A00(c58462jc);
                                            c5vsA00.A03(SharedMedia.A00(c58462jc));
                                            intValue = 0;
                                            treeJNIA0L = c58462jc.A0L(1839623931, C58462jc.class, 43835305);
                                            if (treeJNIA0L == null) {
                                            }
                                        }
                                        break;
                                    case 794342915:
                                        if (!typeName.equals("MessageFile")) {
                                            awl = new AWL(AbstractC10760Rg.A0Z("Unsupported media node for type ", typeName));
                                            break;
                                        } else {
                                            c5vsA00.A07(C5VO.A0A);
                                            c5vsA00.A03(SharedMedia.A01(c58462jc));
                                            String strA0t3 = c58462jc.A0t(-734768633);
                                            if (strA0t3 == null) {
                                                strA0t3 = "";
                                            }
                                            c5vsA00.A0r = strA0t3;
                                            c5vsA00.A07 = c58462jc.getIntValue(-734611587);
                                            HT4 ht4A0J5 = C18N.A0J(c58462jc, C58462jc.class, -1316614820, 1916769602);
                                            if (ht4A0J5 == null || (strA0n = ht4A0J5.A0n()) == null) {
                                                strA0n = "";
                                            }
                                            c5vsA00.A0q = strA0n;
                                            sharedMedia = new SharedMedia(null, AbstractC93734aB.A0p(c5vsA00), strA0l, strA0m, "", "", 0, c58462jc.getBooleanValue(-2024077166));
                                            builder.add((Object) sharedMedia);
                                        }
                                        break;
                                    default:
                                        awl = new AWL(AbstractC10760Rg.A0Z("Unsupported media node for type ", typeName));
                                        break;
                                }
                            } else {
                                awl = new AWL("GraphQL media type is missing");
                            }
                            throw awl;
                        }
                    } else {
                        C18960nH.A0G("MediaResultPage", "Unexpected null media result for shared media query");
                    }
                    c209129wr.A01 = builder.build();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
            }
            interfaceC22113Afv.ATW(c209129wr);
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        InterfaceC22113Afv interfaceC22113Afv = this.A01.A03;
        if (interfaceC22113Afv != null) {
            interfaceC22113Afv.ATZ(th);
        }
    }
}
