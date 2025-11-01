package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.msys.mci.PlatformLogger;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.sdk.mca.MailboxSDK$MediaSendOptions;
import com.facebook.sdk.mca.MailboxSDK$MentionsParams;
import com.facebook.sdk.mca.MailboxSDK$Reply;
import com.facebook.xapp.messaging.composer.send.metadata.AiBotMessageQPLLogMetadata;
import com.facebook.xapp.messaging.composer.send.metadata.SubsequentSendMetadata;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

/* renamed from: X.6vw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C148396vw implements InterfaceC164347m0 {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C113775Vj A0D;
    public final C141616ju A0E;
    public final InterfaceC22039Aeb A0F;
    public final InterfaceC36410HRk A0G;
    public final HeterogeneousMap A0H;
    public final FbUserSession A0I;
    public final C4A5 A0J;
    public final C148406vx A0K;
    public final List A0L;

    public C148396vw(Context context, FbUserSession fbUserSession, C113775Vj c113775Vj, C141616ju c141616ju, C148386vv c148386vv, InterfaceC22039Aeb interfaceC22039Aeb, InterfaceC36410HRk interfaceC36410HRk, HeterogeneousMap heterogeneousMap, List list) {
        C24750yX.A0G(c148386vv, 1);
        C24750yX.A0G(context, 2);
        C24750yX.A0G(heterogeneousMap, 3);
        C24750yX.A0G(fbUserSession, 4);
        C24750yX.A0G(c113775Vj, 5);
        C24750yX.A0G(list, 7);
        this.A00 = context;
        this.A0H = heterogeneousMap;
        this.A0I = fbUserSession;
        this.A0D = c113775Vj;
        this.A0G = interfaceC36410HRk;
        this.A0L = list;
        this.A0F = interfaceC22039Aeb;
        this.A0E = c141616ju;
        this.A03 = AbstractC29061Hl.A00(context, fbUserSession, 65701);
        this.A07 = C273318u.A01(context, 69377);
        this.A0C = C273518x.A00(32774);
        this.A06 = C273518x.A00(68564);
        this.A02 = C273318u.A01(context, 68563);
        this.A01 = C273318u.A01(context, 99412);
        this.A0A = C273518x.A00(83085);
        this.A04 = C273518x.A00(67597);
        this.A05 = C273318u.A01(context, 98413);
        this.A0K = new C148406vx(context);
        this.A0B = C273318u.A00(66144);
        this.A09 = C273318u.A00(82002);
        this.A0J = C1CO.A03();
        this.A08 = C273318u.A00(83241);
    }

    @Override // p000X.InterfaceC164347m0
    public String Azg() {
        return "SdkImageMessageSendBinder";
    }

    @Override // p000X.InterfaceC164347m0
    public boolean BVN(InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        return interfaceC164647mX instanceof C5WZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0189  */
    /* JADX WARN: Type inference failed for: r21v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2, types: [X.0kr] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 3 */
    @Override // p000X.InterfaceC164347m0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CvH(final FbUserSession fbUserSession, final ThreadKey threadKey, final C51R c51r, final InterfaceC164647mX interfaceC164647mX, String str, String str2, boolean z) throws JSONException {
        long jA00;
        boolean z2;
        boolean z3;
        int i;
        Integer numValueOf;
        C154437Jg c154437Jg;
        final boolean z4;
        final C03G c03g;
        Object obj;
        CharSequence charSequence;
        EnumC113145Sj enumC113145Sj;
        Photo photo;
        MediaResource mediaResource;
        EnumC113715Vc enumC113715Vc;
        Long lA0g;
        C24750yX.A0G(threadKey, 0);
        C24750yX.A0G(interfaceC164647mX, 1);
        C24750yX.A0G(fbUserSession, 3);
        C5WZ c5wz = (C5WZ) interfaceC164647mX;
        C24750yX.A0G(c5wz, 0);
        String str3 = c5wz.A09;
        String str4 = c5wz.A0A;
        if (str4 == null || (lA0g = AbstractC18180ln.A0g(str4)) == null) {
            C273418w.A0G(this.A0C);
            jA00 = AbstractC09130Jc.A00();
        } else {
            jA00 = lA0g.longValue();
        }
        Long lValueOf = Long.valueOf(jA00);
        if (str3 != null) {
            this.A0D.A02(this.A00, threadKey, lValueOf, str3, false);
        }
        if (z && threadKey.A19() && C18N.A1X(this.A0J, 72340525009343891L)) {
            C877146l c877146l = (C877146l) C273418w.A0D(this.A03);
            Long lValueOf2 = Long.valueOf(threadKey.A15() ? OdexSchemeArtXdex.STATE_PGO_NEEDED : 0L);
            long jA0x = threadKey.A0x();
            String str5 = c5wz.A08;
            String strValueOf = String.valueOf(jA00);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c877146l, 0);
            C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
            int iA03 = AbstractC62092re.A03(c1070751eA07, "resendMessageV2");
            C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new NsO(c1070751eA07, c877146l, lValueOf2, str5, strValueOf, iA03, jA0x), false), iA03);
            return;
        }
        String strA01 = ((C112785Qg) this.A06.A00.get()).A01(threadKey);
        Context context = this.A00;
        ImmutableList immutableList = c5wz.A01;
        C150016yf c150016yf = (C150016yf) this.A07.A00.get();
        C148406vx c148406vx = this.A0K;
        EEN een = (EEN) this.A01.A00.get();
        C24750yX.A0G(immutableList, 2);
        C24750yX.A0G(c150016yf, 4);
        C24750yX.A0G(c148406vx, 5);
        C24750yX.A0G(een, 6);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        List arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        Iterator it = immutableList.iterator();
        boolean z5 = false;
        while (it.hasNext()) {
            Photo photo2 = (Photo) it.next();
            C24750yX.A0F(photo2);
            MediaResource mediaResourceA00 = c150016yf.A00(fbUserSession, photo2, true);
            boolean z6 = photo2.A0K;
            if (z6 || photo2.A0E != null) {
                mediaResourceA00 = c148406vx.A02(mediaResourceA00, z6);
                z5 = z6;
            }
            Uri uriA04 = mediaResourceA00.A0G;
            if (uriA04 == null) {
                try {
                    uriA04 = C0C4.A04(photo2.A0G);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                if (uriA04 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
            }
            String string = "";
            arrayList8.add("");
            String path = uriA04.getPath();
            if (path == null || !new File(path).exists()) {
                een.A00(context, 2132023194);
            } else if (!z6) {
                int i2 = C24750yX.areEqual(photo2.A0F, EnumC118355hZ.A02.value) ? 3 : 2;
                arrayList.add(Integer.valueOf(i2));
                String str6 = mediaResourceA00.A0y;
                if (str6 == null) {
                    str6 = photo2.A0F;
                    C24750yX.A0C(str6);
                }
                if (AbstractC18130li.A0V(str6, "jpg", false) || str6 == null) {
                    str6 = "image/jpeg";
                }
                arrayList3.add(str6);
                int i3 = mediaResourceA00.A00;
                Integer numValueOf2 = Integer.valueOf(i3);
                if (i3 <= 0 || numValueOf2 == null) {
                    i3 = photo2.A01;
                }
                arrayList4.add(Integer.valueOf(i3));
                int i4 = mediaResourceA00.A04;
                Integer numValueOf3 = Integer.valueOf(i4);
                if (i4 <= 0 || numValueOf3 == null) {
                    i4 = photo2.A02;
                }
                arrayList5.add(Integer.valueOf(i4));
                String path2 = uriA04.getPath();
                if (path2 == null) {
                    path2 = "";
                }
                arrayList2.add(path2);
                String str7 = mediaResourceA00.A0s;
                if (str7 == null) {
                    str7 = "";
                }
                arrayList6.add(str7);
                arrayList7.add(Long.valueOf(mediaResourceA00.A07));
                Uri uriA042 = mediaResourceA00.A0F;
                if (uriA042 == null || uriA042.equals(Uri.EMPTY)) {
                    String str8 = photo2.A0H;
                    if (str8 == null || str8.length() == 0) {
                        uriA042 = uriA04;
                    } else {
                        try {
                            uriA042 = C0C4.A04(str8);
                        } catch (SecurityException | UnsupportedOperationException unused2) {
                        }
                        if (uriA042 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        i4 = photo2.A04;
                        i3 = photo2.A03;
                    }
                }
                arrayList10.add(Integer.valueOf(i4));
                arrayList11.add(Integer.valueOf(i3));
                C24750yX.A0G(uriA042, 0);
                String path3 = uriA042.getPath();
                if (path3 == null || (new File(path3).exists() && (string = uriA042.toString()) != null)) {
                    arrayList9.add(string);
                }
                MediaResource mediaResource2 = photo2.A06;
                int i5 = 0;
                int i6 = mediaResource2 != null ? (int) mediaResource2.A08 : 0;
                if (z6 || C24750yX.areEqual(photo2.A0F, EnumC118355hZ.A02.value)) {
                    i5 = i6;
                    if (i6 == 0) {
                        i5 = 1;
                    }
                }
                arrayList12.add(Integer.valueOf(i5));
                arrayList13.add(0);
            }
        }
        if (!z5) {
            arrayList12 = C17700kr.A00;
        }
        C24750yX.A0G(C17700kr.A00, 14);
        if (str4 != null) {
            int iHashCode = str4.hashCode();
            InterfaceC36410HRk interfaceC36410HRk = this.A0G;
            if (interfaceC36410HRk != null) {
                AbstractC113835Vp.A00(interfaceC36410HRk, "SEND_MESSAGE_API_START", iHashCode);
            }
        }
        C186248pg c186248pg = (C186248pg) c5wz.B09(C8t7.A00);
        boolean z7 = false;
        if (c186248pg != null) {
            z2 = c186248pg.A00;
        }
        boolean zA13 = threadKey.A13();
        if (!zA13 && immutableList.size() == 1 && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312806029465384L) && !z2) {
            z7 = true;
        }
        C143026mR c143026mR = (C143026mR) c5wz.B09(C1296468p.A00);
        String string2 = null;
        Long lA0g2 = null;
        string2 = null;
        Integer num = c143026mR != null ? c143026mR.A00 : null;
        if (immutableList.isEmpty() || (photo = (Photo) immutableList.get(0)) == null || (mediaResource = photo.A06) == null || (enumC113715Vc = mediaResource.A0Q) == null) {
            z3 = false;
        } else {
            z3 = true;
            if (!enumC113715Vc.equals(EnumC113715Vc.A04)) {
            }
        }
        String str9 = immutableList.size() == 1 ? ((Photo) immutableList.get(0)).A0E : null;
        C5WK c5wk = C5WK.A00;
        C131036Em c131036Em = (C131036Em) c5wz.B09(c5wk);
        Integer numValueOf4 = (c131036Em == null || (enumC113145Sj = c131036Em.A01) == null) ? null : Integer.valueOf(enumC113145Sj.serverConstant);
        Integer num2 = C0RG.A01;
        if ((num == num2 || num == C0RG.A0C) && C18N.A1X(C1CO.A08(), 36323023756480256L)) {
            i = 8;
        } else {
            if (c5wz.B09(c5wk) == null) {
                if (immutableList.size() == 1) {
                    Photo photo3 = (Photo) immutableList.get(0);
                    if ((photo3 != null ? photo3.A0C : null) == num2) {
                        i = 15;
                    }
                }
                numValueOf = null;
                Integer numValueOf5 = null;
                if (num != null) {
                    int iIntValue = num.intValue();
                    int i7 = 1;
                    if (iIntValue == 1) {
                        i7 = 0;
                    } else if (iIntValue != 2) {
                        if (iIntValue == 3) {
                            numValueOf5 = 2;
                        }
                    }
                    numValueOf5 = Integer.valueOf(i7);
                }
                boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312806026450714L);
                boolean z8 = ((AbstractC187088rA) interfaceC164647mX).B09(C1520279j.A00) != null;
                MailboxSDK$MediaSendOptions mailboxSDK$MediaSendOptions = new MailboxSDK$MediaSendOptions();
                mailboxSDK$MediaSendOptions.shouldTranscode = true;
                mailboxSDK$MediaSendOptions.sendByServer = Boolean.valueOf(z7);
                mailboxSDK$MediaSendOptions.shouldDedupe = Boolean.valueOf(zAc4);
                mailboxSDK$MediaSendOptions.useFilePathUpload = false;
                mailboxSDK$MediaSendOptions.visualMessageEphemeralityType = numValueOf5;
                mailboxSDK$MediaSendOptions.attachmentType = numValueOf;
                mailboxSDK$MediaSendOptions.isHD = Boolean.valueOf(z3);
                mailboxSDK$MediaSendOptions.localPlaintextHash = str9;
                mailboxSDK$MediaSendOptions.powerUpStyle = numValueOf4;
                mailboxSDK$MediaSendOptions.performActionAsPage = Boolean.valueOf(z8);
                C1298569k c1298569k = C1298569k.A00;
                C186288pk c186288pk = (C186288pk) c5wz.B09(c1298569k);
                MailboxSDK$MentionsParams mailboxSDK$MentionsParamsA00 = (c186288pk != null || (charSequence = (CharSequence) c186288pk.A00) == null || AbstractC18130li.A0Q(charSequence)) ? null : ((C81N) C273418w.A0D(this.A04)).A00(threadKey, charSequence);
                MailboxSDK$Reply mailboxSDK$ReplyA00 = C81I.A00.A00(interfaceC164647mX);
                this.A02.A00.get();
                LoggingOption loggingOptionA00 = C112735Qb.A00(null, c51r == null ? Integer.valueOf(c51r.f380id) : null, Integer.valueOf(this.A0D.A00(threadKey, false)), lValueOf, null, str3, str2, str);
                C113765Vi c113765ViA00 = ((C5WG) this.A0A.A00.get()).A00(interfaceC164647mX);
                final EnumC198429Yx enumC198429YxA01 = C81T.A01(interfaceC164647mX, zA13);
                c154437Jg = (C154437Jg) c5wz.B09(C5WS.A00);
                if (c154437Jg == null) {
                    z4 = c154437Jg.A02;
                }
                c03g = new C03G();
                if (!zA13 || z4) {
                    c03g.element = C18O.A0e();
                }
                String strA00 = ((C5W4) this.A05.A00.get()).A00(fbUserSession, threadKey, this.A0H, interfaceC164647mX, (String) c03g.element, this.A0L);
                MailboxCallback mailboxCallback = new MailboxCallback() { // from class: X.8tB
                    /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
                    @Override // com.facebook.msys.mca.MailboxCallback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public /* bridge */ /* synthetic */ void onCompletion(Object obj2) {
                        boolean z9;
                        C32644FTe c32644FTe = (C32644FTe) obj2;
                        C24750yX.A0G(c32644FTe, 0);
                        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                        String str10 = abstractC187088rA.A0A;
                        if (str10 != null) {
                            int iHashCode2 = str10.hashCode();
                            C148396vw c148396vw = this;
                            InterfaceC36410HRk interfaceC36410HRk2 = c148396vw.A0G;
                            if (interfaceC36410HRk2 != null) {
                                AbstractC113835Vp.A00(interfaceC36410HRk2, "SEND_MESSAGE_API_END", iHashCode2);
                            }
                            List list = c32644FTe.A00;
                            if (list != null) {
                                List listA0m = AbstractC12100Xa.A0m(list);
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                for (Object obj3 : listA0m) {
                                    if ((obj3 instanceof String) && obj3 != null) {
                                        arrayListA0t.add(obj3);
                                    }
                                }
                                if (arrayListA0t.isEmpty()) {
                                    return;
                                }
                                AbstractC165607oQ.A0I(c148396vw.A0B).get();
                                C186378pt c186378pt = (C186378pt) abstractC187088rA.B09(C5W8.A00);
                                String str11 = c186378pt != null ? c186378pt.A01 : null;
                                C273418w.A0G(c148396vw.A09);
                                SubsequentSendMetadata subsequentSendMetadata = (SubsequentSendMetadata) abstractC187088rA.B09(C81B.A00);
                                if (subsequentSendMetadata != null) {
                                    z9 = subsequentSendMetadata.A00;
                                }
                                ThreadKey threadKey2 = threadKey;
                                boolean z10 = z4;
                                C51R c51r2 = c51r;
                                C03G c03g2 = c03g;
                                EnumC198429Yx enumC198429Yx = enumC198429YxA01;
                                Iterator it2 = arrayListA0t.iterator();
                                while (it2.hasNext()) {
                                    String str12 = (String) it2.next();
                                    C141616ju c141616ju = c148396vw.A0E;
                                    if (c141616ju != null) {
                                        String strA002 = C81U.A00(C0RG.A01);
                                        String strName = c51r2 != null ? c51r2.name() : null;
                                        String str13 = (String) c03g2.element;
                                        String strValueOf2 = String.valueOf(enumC198429Yx);
                                        AiBotMessageQPLLogMetadata aiBotMessageQPLLogMetadata = (AiBotMessageQPLLogMetadata) abstractC187088rA.B09(C81C.A00);
                                        c141616ju.A07(threadKey2, str12, str11, strA002, strName, str13, strValueOf2, z10, z9, aiBotMessageQPLLogMetadata != null ? aiBotMessageQPLLogMetadata.A00 : false);
                                    }
                                }
                                c148396vw.A0F.CgG(str10, arrayListA0t);
                            }
                        }
                    }
                };
                if (arrayList2.isEmpty()) {
                    C877146l c877146l2 = (C877146l) this.A03.A00.get();
                    C186288pk c186288pk2 = (C186288pk) c5wz.B09(c1298569k);
                    if (c186288pk2 != null && (obj = c186288pk2.A00) != null) {
                        string2 = obj.toString();
                    }
                    c877146l2.A0N(c113765ViA00, loggingOptionA00, mailboxSDK$MediaSendOptions, mailboxSDK$MentionsParamsA00, mailboxSDK$ReplyA00, Long.valueOf(Long.parseLong(((FbUserSessionImpl) fbUserSession).A02)), strA01, string2, strA00, arrayList2, arrayList3, arrayList4, arrayList5, arrayList12, arrayList9, arrayList3, arrayList11, arrayList10).A00(mailboxCallback);
                    return;
                }
                if (str4 != null && (lA0g2 = AbstractC18180ln.A0g(str4)) != null) {
                    long jLongValue = lA0g2.longValue();
                    InterfaceC36410HRk interfaceC36410HRk2 = this.A0G;
                    if (interfaceC36410HRk2 != null) {
                        interfaceC36410HRk2.A8U(C18O.A00(jLongValue), "failure_reason", "imageFilePathListIsNullOrEmpty");
                    }
                }
                if (!ThreadKey.A0Y(threadKey) || str4 == null || !C18N.A1X(C1CO.A08(), 36324909244307448L) || lA0g2 == null) {
                    return;
                }
                C273418w.A0G(this.A08);
                PlatformLogger.platformEventStructuredLoggerFBNEndS2SFlowWithErrorForMedia(lA0g2.longValue(), 0, "image_path_empty", null, 0);
                return;
            }
            i = 3;
        }
        numValueOf = Integer.valueOf(i);
        Integer numValueOf52 = null;
        if (num != null) {
        }
        boolean zAc42 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312806026450714L);
        if (((AbstractC187088rA) interfaceC164647mX).B09(C1520279j.A00) != null) {
        }
        MailboxSDK$MediaSendOptions mailboxSDK$MediaSendOptions2 = new MailboxSDK$MediaSendOptions();
        mailboxSDK$MediaSendOptions2.shouldTranscode = true;
        mailboxSDK$MediaSendOptions2.sendByServer = Boolean.valueOf(z7);
        mailboxSDK$MediaSendOptions2.shouldDedupe = Boolean.valueOf(zAc42);
        mailboxSDK$MediaSendOptions2.useFilePathUpload = false;
        mailboxSDK$MediaSendOptions2.visualMessageEphemeralityType = numValueOf52;
        mailboxSDK$MediaSendOptions2.attachmentType = numValueOf;
        mailboxSDK$MediaSendOptions2.isHD = Boolean.valueOf(z3);
        mailboxSDK$MediaSendOptions2.localPlaintextHash = str9;
        mailboxSDK$MediaSendOptions2.powerUpStyle = numValueOf4;
        mailboxSDK$MediaSendOptions2.performActionAsPage = Boolean.valueOf(z8);
        C1298569k c1298569k2 = C1298569k.A00;
        C186288pk c186288pk3 = (C186288pk) c5wz.B09(c1298569k2);
        if (c186288pk3 != null) {
        }
        MailboxSDK$Reply mailboxSDK$ReplyA002 = C81I.A00.A00(interfaceC164647mX);
        this.A02.A00.get();
        LoggingOption loggingOptionA002 = C112735Qb.A00(null, c51r == null ? Integer.valueOf(c51r.f380id) : null, Integer.valueOf(this.A0D.A00(threadKey, false)), lValueOf, null, str3, str2, str);
        C113765Vi c113765ViA002 = ((C5WG) this.A0A.A00.get()).A00(interfaceC164647mX);
        final EnumC198429Yx enumC198429YxA012 = C81T.A01(interfaceC164647mX, zA13);
        c154437Jg = (C154437Jg) c5wz.B09(C5WS.A00);
        if (c154437Jg == null) {
        }
        c03g = new C03G();
        if (!zA13) {
            c03g.element = C18O.A0e();
        }
        String strA002 = ((C5W4) this.A05.A00.get()).A00(fbUserSession, threadKey, this.A0H, interfaceC164647mX, (String) c03g.element, this.A0L);
        MailboxCallback mailboxCallback2 = new MailboxCallback() { // from class: X.8tB
            /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
            @Override // com.facebook.msys.mca.MailboxCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ void onCompletion(Object obj2) {
                boolean z9;
                C32644FTe c32644FTe = (C32644FTe) obj2;
                C24750yX.A0G(c32644FTe, 0);
                AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                String str10 = abstractC187088rA.A0A;
                if (str10 != null) {
                    int iHashCode2 = str10.hashCode();
                    C148396vw c148396vw = this;
                    InterfaceC36410HRk interfaceC36410HRk22 = c148396vw.A0G;
                    if (interfaceC36410HRk22 != null) {
                        AbstractC113835Vp.A00(interfaceC36410HRk22, "SEND_MESSAGE_API_END", iHashCode2);
                    }
                    List list = c32644FTe.A00;
                    if (list != null) {
                        List listA0m = AbstractC12100Xa.A0m(list);
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        for (Object obj3 : listA0m) {
                            if ((obj3 instanceof String) && obj3 != null) {
                                arrayListA0t.add(obj3);
                            }
                        }
                        if (arrayListA0t.isEmpty()) {
                            return;
                        }
                        AbstractC165607oQ.A0I(c148396vw.A0B).get();
                        C186378pt c186378pt = (C186378pt) abstractC187088rA.B09(C5W8.A00);
                        String str11 = c186378pt != null ? c186378pt.A01 : null;
                        C273418w.A0G(c148396vw.A09);
                        SubsequentSendMetadata subsequentSendMetadata = (SubsequentSendMetadata) abstractC187088rA.B09(C81B.A00);
                        if (subsequentSendMetadata != null) {
                            z9 = subsequentSendMetadata.A00;
                        }
                        ThreadKey threadKey2 = threadKey;
                        boolean z10 = z4;
                        C51R c51r2 = c51r;
                        C03G c03g2 = c03g;
                        EnumC198429Yx enumC198429Yx = enumC198429YxA012;
                        Iterator it2 = arrayListA0t.iterator();
                        while (it2.hasNext()) {
                            String str12 = (String) it2.next();
                            C141616ju c141616ju = c148396vw.A0E;
                            if (c141616ju != null) {
                                String strA0022 = C81U.A00(C0RG.A01);
                                String strName = c51r2 != null ? c51r2.name() : null;
                                String str13 = (String) c03g2.element;
                                String strValueOf2 = String.valueOf(enumC198429Yx);
                                AiBotMessageQPLLogMetadata aiBotMessageQPLLogMetadata = (AiBotMessageQPLLogMetadata) abstractC187088rA.B09(C81C.A00);
                                c141616ju.A07(threadKey2, str12, str11, strA0022, strName, str13, strValueOf2, z10, z9, aiBotMessageQPLLogMetadata != null ? aiBotMessageQPLLogMetadata.A00 : false);
                            }
                        }
                        c148396vw.A0F.CgG(str10, arrayListA0t);
                    }
                }
            }
        };
        if (arrayList2.isEmpty()) {
        }
    }
}
