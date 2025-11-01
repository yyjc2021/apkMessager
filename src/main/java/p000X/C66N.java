package p000X;

import android.net.Uri;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.66N, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C66N implements InterfaceC88784By {
    public final InterfaceC88784By A00;
    public final C2F5 A01;

    public C66N(InterfaceC88784By interfaceC88784By, C2F5 c2f5) {
        C24750yX.A0G(c2f5, 2);
        this.A00 = interfaceC88784By;
        this.A01 = c2f5;
    }

    @Override // p000X.InterfaceC88784By
    public void CjS(final InterfaceC877346o interfaceC877346o, final C4Hb c4Hb) throws NumberFormatException {
        Object next;
        Object next2;
        C24750yX.A0G(interfaceC877346o, 0);
        C24750yX.A0G(c4Hb, 1);
        C46J c46j = (C46J) c4Hb;
        C2CD c2cd = c46j.A07;
        Uri uri = c2cd.A05;
        if (!C2B6.A00().Bc3()) {
            final InterfaceC90394Jt interfaceC90394Jt = c46j.A05;
            interfaceC90394Jt.CMi(c4Hb, "MediaManagerProducer");
            c4Hb.Ck4("mp_resolution_code", C66P.A0V);
            if (c2cd instanceof C2L1) {
                interfaceC90394Jt.CMg(c4Hb, "MediaManagerProducer", null);
                this.A00.CjS(interfaceC877346o, c4Hb);
                return;
            }
            C2F5 c2f5 = this.A01;
            C24750yX.A0C(uri);
            InterfaceC164187lj interfaceC164187lj = new InterfaceC164187lj() { // from class: X.66Q
                @Override // p000X.InterfaceC164187lj
                public void Bvk(C2D2 c2d2) {
                    interfaceC90394Jt.CMg(c4Hb, "MediaManagerProducer", null);
                    interfaceC877346o.CHQ(c2d2, 1);
                }

                /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
                /* JADX WARN: Removed duplicated region for block: B:39:0x009b  */
                /* JADX WARN: Removed duplicated region for block: B:52:0x00d9  */
                /* JADX WARN: Removed duplicated region for block: B:57:0x00e7  */
                /* JADX WARN: Removed duplicated region for block: B:62:0x00f5  */
                /* JADX WARN: Removed duplicated region for block: B:67:0x0103  */
                /* JADX WARN: Removed duplicated region for block: B:72:0x0111  */
                /* JADX WARN: Removed duplicated region for block: B:80:0x012d  */
                /* JADX WARN: Removed duplicated region for block: B:82:0x0138  */
                @Override // p000X.InterfaceC164187lj
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void CEJ(C1291466p c1291466p, String str) {
                    int iIntValue;
                    Object obj;
                    int iA00;
                    Object obj2;
                    Object obj3;
                    Object obj4;
                    Object obj5;
                    Object obj6;
                    Object obj7;
                    String str2;
                    Integer num;
                    C4Hb c4Hb2 = c4Hb;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String str3 = ConstantsKt.CAMERA_ID_BACK;
                    Object obj8 = ConstantsKt.CAMERA_ID_FRONT;
                    if (c1291466p == null) {
                        obj8 = ConstantsKt.CAMERA_ID_BACK;
                    }
                    linkedHashMap.put("is_metadata_empty", obj8);
                    if (c1291466p != null) {
                        linkedHashMap.put(TraceFieldType.ContentType, String.valueOf(c1291466p.A02));
                        Integer num2 = c1291466p.A07;
                        iIntValue = num2 != null ? num2.intValue() : C66z.A00(C0RG.A00);
                    }
                    linkedHashMap.put("media_type", String.valueOf(iIntValue));
                    linkedHashMap.put("xma_content_type", String.valueOf((c1291466p == null || (num = c1291466p.A08) == null) ? 0 : num.intValue()));
                    if (c1291466p != null && (str2 = c1291466p.A0F) != null) {
                        linkedHashMap.put("mime_type", str2);
                    }
                    if (c1291466p != null) {
                        boolean z = c1291466p.A0N;
                        obj = ConstantsKt.CAMERA_ID_BACK;
                        if (!z) {
                            obj = ConstantsKt.CAMERA_ID_FRONT;
                        }
                    }
                    linkedHashMap.put("is_legacy_attachment", obj);
                    if (c1291466p == null) {
                        iA00 = AbstractC1291666r.A00(C0RG.A00);
                    } else {
                        String str4 = c1291466p.A0K;
                        if (str4 != null) {
                            linkedHashMap.put("scan_lengths", str4);
                        }
                        String str5 = c1291466p.A0J;
                        if (str5 != null) {
                            linkedHashMap.put("receiver_fetch_id", str5);
                        }
                        iA00 = c1291466p.A03;
                        if (Integer.valueOf(iA00) == null) {
                        }
                    }
                    linkedHashMap.put("mcd_attachment_type", String.valueOf(iA00));
                    if (c1291466p != null) {
                        boolean zAreEqual = C24750yX.areEqual(c1291466p.A06, true);
                        obj2 = ConstantsKt.CAMERA_ID_BACK;
                        if (!zAreEqual) {
                            obj2 = ConstantsKt.CAMERA_ID_FRONT;
                        }
                    }
                    linkedHashMap.put("has_cutover_message", obj2);
                    if (c1291466p != null && c1291466p.A02 == AbstractC1291566q.A00(C0RG.A01) && c1291466p.A0K != null) {
                        linkedHashMap.put("pjpeg-preview-bytes-requested", String.valueOf(c1291466p.A01));
                        linkedHashMap.put("pjpeg-preview-scan-number", String.valueOf(c1291466p.A00));
                    }
                    if (str != null) {
                        linkedHashMap.put("error", str);
                    }
                    if (c1291466p != null) {
                        byte[] bArr = c1291466p.A0R;
                        obj3 = ConstantsKt.CAMERA_ID_BACK;
                        if (bArr == null) {
                            obj3 = ConstantsKt.CAMERA_ID_FRONT;
                        }
                    }
                    linkedHashMap.put("has_sidecar", obj3);
                    if (c1291466p != null) {
                        byte[] bArr2 = c1291466p.A0Q;
                        obj4 = ConstantsKt.CAMERA_ID_BACK;
                        if (bArr2 == null) {
                            obj4 = ConstantsKt.CAMERA_ID_FRONT;
                        }
                    }
                    linkedHashMap.put("has_plaintext_hash", obj4);
                    if (c1291466p != null) {
                        byte[] bArr3 = c1291466p.A0O;
                        obj5 = ConstantsKt.CAMERA_ID_BACK;
                        if (bArr3 == null) {
                            obj5 = ConstantsKt.CAMERA_ID_FRONT;
                        }
                    }
                    linkedHashMap.put("has_file_enc", obj5);
                    if (c1291466p != null) {
                        byte[] bArr4 = c1291466p.A0P;
                        obj6 = ConstantsKt.CAMERA_ID_BACK;
                        if (bArr4 == null) {
                            obj6 = ConstantsKt.CAMERA_ID_FRONT;
                        }
                    }
                    linkedHashMap.put("has_media_key", obj6);
                    if (c1291466p != null) {
                        Long l = c1291466p.A0A;
                        obj7 = ConstantsKt.CAMERA_ID_BACK;
                        if (l == null) {
                            obj7 = ConstantsKt.CAMERA_ID_FRONT;
                        }
                    }
                    linkedHashMap.put("has_media_key_timestamp", obj7);
                    if (c1291466p == null || c1291466p.A0C == null) {
                        str3 = ConstantsKt.CAMERA_ID_FRONT;
                    }
                    linkedHashMap.put("has_direct_path", str3);
                    c4Hb2.Ck4("mp_media_metadata", linkedHashMap);
                }

                @Override // p000X.InterfaceC164187lj
                public void CFS(C1290466e c1290466e, String str) {
                    C3La c3La;
                    List list;
                    if (c1290466e == null || str != null) {
                        StringBuilder sbA0n = AnonymousClass001.A0n("processed metadata is ");
                        sbA0n.append(c1290466e);
                        String strA0n = C18P.A0n(", errorMsg: ", str, sbA0n);
                        C18960nH.A0E("[MP] MediaManagerProducer", strA0n);
                        InterfaceC877346o interfaceC877346o2 = interfaceC877346o;
                        C4Hb c4Hb2 = c4Hb;
                        InterfaceC90394Jt interfaceC90394Jt2 = interfaceC90394Jt;
                        Throwable th = new Throwable(strA0n);
                        C66P c66p = C66P.A0B;
                        interfaceC90394Jt2.CMe(c4Hb2, "MediaManagerProducer", th, null);
                        c4Hb2.Ck4("mp_resolution_code", c66p);
                        interfaceC877346o2.onFailure(th);
                        return;
                    }
                    final C66N c66n = this;
                    final InterfaceC877346o interfaceC877346o3 = interfaceC877346o;
                    final C4Hb c4Hb3 = c4Hb;
                    InterfaceC90394Jt interfaceC90394Jt3 = interfaceC90394Jt;
                    C2CD c2cd2 = ((C46J) c4Hb3).A07;
                    if (!c1290466e.A07) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Required arguments missed: encrypted payload is ");
                        sbA0k.append(c1290466e.A03);
                        sbA0k.append(", receiver fetch cdn uri is ");
                        sbA0k.append(c1290466e.A02);
                        sbA0k.append(", persisted path is ");
                        sbA0k.append(c1290466e.A01);
                        sbA0k.append(", destination uri is ");
                        C18960nH.A0E("[MP] MediaManagerProducer", AnonymousClass001.A0b(c1290466e.A00, sbA0k));
                        Throwable th2 = new Throwable("failed to build e2eeImageRequest");
                        C66P c66p2 = C66P.A0B;
                        interfaceC90394Jt3.CMe(c4Hb3, "MediaManagerProducer", th2, null);
                        c4Hb3.Ck4("mp_resolution_code", c66p2);
                        interfaceC877346o3.onFailure(th2);
                        return;
                    }
                    C1292166w c1292166wA00 = AbstractC1292066v.A00(c1290466e);
                    C1290166a c1290166aA02 = c66n.A01.A02();
                    C2F8 c2f8A02 = C2F8.A02(c2cd2);
                    C1291766s c1291766s = c1290466e.A03;
                    if (c1291766s == null || !c1291766s.A09 || (list = c1291766s.A07) == null) {
                        c3La = null;
                    } else {
                        int i = c1291766s.A01;
                        c3La = i == -1 ? new C3La(0, Integer.MAX_VALUE) : C3DO.A00(AbstractC12100Xa.A0F(list.subList(0, i)) - 1);
                    }
                    c2f8A02.A03 = c3La;
                    c2f8A02.A0K = c1290166aA02.A0G;
                    Uri uri2 = c1290466e.A00;
                    if (uri2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    final C50602Ku c50602Ku = new C50602Ku(c4Hb3, new C2L1(uri2, c1290466e.A02, c1290466e.A01, EnumC49252Fb.DYNAMIC, c2f8A02, c1291766s, c1292166wA00, c1290466e.A05));
                    C4L0 c4l0 = new C4L0(interfaceC877346o3, c4Hb3, c50602Ku, c66n) { // from class: X.66x
                        public final C4Hb A00;
                        public final C4Hb A01;
                        public final /* synthetic */ C66N A02;

                        {
                            this.A02 = c66n;
                            this.A00 = c4Hb3;
                            this.A01 = c50602Ku;
                        }

                        @Override // p000X.C4EF
                        public /* bridge */ /* synthetic */ void A05(Object obj, int i2) {
                            this.A00.Ck5(this.A01.Anh());
                            ((C4L0) this).A00.CHQ(obj, i2);
                        }

                        @Override // p000X.C4EF
                        public void A06(Throwable th3) {
                            C24750yX.A0G(th3, 0);
                            this.A00.Ck5(this.A01.Anh());
                            ((C4L0) this).A00.onFailure(th3);
                        }
                    };
                    interfaceC90394Jt3.CMg(c4Hb3, "MediaManagerProducer", null);
                    c66n.A00.CjS(c4l0, c50602Ku);
                }
            };
            C66R c66r = new C66R();
            int i = c46j.A06.mValue;
            Iterator<E> it = C66S.A00.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                } else {
                    next2 = it.next();
                    if (((C66S) next2).value == i) {
                        break;
                    }
                }
            }
            C66S c66s = (C66S) next2;
            if (c66s == null) {
                c66s = C66S.A05;
            }
            c2f5.A05(uri, c66r, c66s, interfaceC164187lj);
            return;
        }
        C2B6.A03("MediaManagerProducer#produceResults");
        try {
            final InterfaceC90394Jt interfaceC90394Jt2 = c46j.A05;
            interfaceC90394Jt2.CMi(c4Hb, "MediaManagerProducer");
            c4Hb.Ck4("mp_resolution_code", C66P.A0V);
            if (c2cd instanceof C2L1) {
                interfaceC90394Jt2.CMg(c4Hb, "MediaManagerProducer", null);
                this.A00.CjS(interfaceC877346o, c4Hb);
            } else {
                C2F5 c2f52 = this.A01;
                C24750yX.A0C(uri);
                InterfaceC164187lj interfaceC164187lj2 = new InterfaceC164187lj() { // from class: X.66Q
                    @Override // p000X.InterfaceC164187lj
                    public void Bvk(C2D2 c2d2) {
                        interfaceC90394Jt2.CMg(c4Hb, "MediaManagerProducer", null);
                        interfaceC877346o.CHQ(c2d2, 1);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
                    /* JADX WARN: Removed duplicated region for block: B:39:0x009b  */
                    /* JADX WARN: Removed duplicated region for block: B:52:0x00d9  */
                    /* JADX WARN: Removed duplicated region for block: B:57:0x00e7  */
                    /* JADX WARN: Removed duplicated region for block: B:62:0x00f5  */
                    /* JADX WARN: Removed duplicated region for block: B:67:0x0103  */
                    /* JADX WARN: Removed duplicated region for block: B:72:0x0111  */
                    /* JADX WARN: Removed duplicated region for block: B:80:0x012d  */
                    /* JADX WARN: Removed duplicated region for block: B:82:0x0138  */
                    @Override // p000X.InterfaceC164187lj
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void CEJ(C1291466p c1291466p, String str) {
                        int iIntValue;
                        Object obj;
                        int iA00;
                        Object obj2;
                        Object obj3;
                        Object obj4;
                        Object obj5;
                        Object obj6;
                        Object obj7;
                        String str2;
                        Integer num;
                        C4Hb c4Hb2 = c4Hb;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        String str3 = ConstantsKt.CAMERA_ID_BACK;
                        Object obj8 = ConstantsKt.CAMERA_ID_FRONT;
                        if (c1291466p == null) {
                            obj8 = ConstantsKt.CAMERA_ID_BACK;
                        }
                        linkedHashMap.put("is_metadata_empty", obj8);
                        if (c1291466p != null) {
                            linkedHashMap.put(TraceFieldType.ContentType, String.valueOf(c1291466p.A02));
                            Integer num2 = c1291466p.A07;
                            iIntValue = num2 != null ? num2.intValue() : C66z.A00(C0RG.A00);
                        }
                        linkedHashMap.put("media_type", String.valueOf(iIntValue));
                        linkedHashMap.put("xma_content_type", String.valueOf((c1291466p == null || (num = c1291466p.A08) == null) ? 0 : num.intValue()));
                        if (c1291466p != null && (str2 = c1291466p.A0F) != null) {
                            linkedHashMap.put("mime_type", str2);
                        }
                        if (c1291466p != null) {
                            boolean z = c1291466p.A0N;
                            obj = ConstantsKt.CAMERA_ID_BACK;
                            if (!z) {
                                obj = ConstantsKt.CAMERA_ID_FRONT;
                            }
                        }
                        linkedHashMap.put("is_legacy_attachment", obj);
                        if (c1291466p == null) {
                            iA00 = AbstractC1291666r.A00(C0RG.A00);
                        } else {
                            String str4 = c1291466p.A0K;
                            if (str4 != null) {
                                linkedHashMap.put("scan_lengths", str4);
                            }
                            String str5 = c1291466p.A0J;
                            if (str5 != null) {
                                linkedHashMap.put("receiver_fetch_id", str5);
                            }
                            iA00 = c1291466p.A03;
                            if (Integer.valueOf(iA00) == null) {
                            }
                        }
                        linkedHashMap.put("mcd_attachment_type", String.valueOf(iA00));
                        if (c1291466p != null) {
                            boolean zAreEqual = C24750yX.areEqual(c1291466p.A06, true);
                            obj2 = ConstantsKt.CAMERA_ID_BACK;
                            if (!zAreEqual) {
                                obj2 = ConstantsKt.CAMERA_ID_FRONT;
                            }
                        }
                        linkedHashMap.put("has_cutover_message", obj2);
                        if (c1291466p != null && c1291466p.A02 == AbstractC1291566q.A00(C0RG.A01) && c1291466p.A0K != null) {
                            linkedHashMap.put("pjpeg-preview-bytes-requested", String.valueOf(c1291466p.A01));
                            linkedHashMap.put("pjpeg-preview-scan-number", String.valueOf(c1291466p.A00));
                        }
                        if (str != null) {
                            linkedHashMap.put("error", str);
                        }
                        if (c1291466p != null) {
                            byte[] bArr = c1291466p.A0R;
                            obj3 = ConstantsKt.CAMERA_ID_BACK;
                            if (bArr == null) {
                                obj3 = ConstantsKt.CAMERA_ID_FRONT;
                            }
                        }
                        linkedHashMap.put("has_sidecar", obj3);
                        if (c1291466p != null) {
                            byte[] bArr2 = c1291466p.A0Q;
                            obj4 = ConstantsKt.CAMERA_ID_BACK;
                            if (bArr2 == null) {
                                obj4 = ConstantsKt.CAMERA_ID_FRONT;
                            }
                        }
                        linkedHashMap.put("has_plaintext_hash", obj4);
                        if (c1291466p != null) {
                            byte[] bArr3 = c1291466p.A0O;
                            obj5 = ConstantsKt.CAMERA_ID_BACK;
                            if (bArr3 == null) {
                                obj5 = ConstantsKt.CAMERA_ID_FRONT;
                            }
                        }
                        linkedHashMap.put("has_file_enc", obj5);
                        if (c1291466p != null) {
                            byte[] bArr4 = c1291466p.A0P;
                            obj6 = ConstantsKt.CAMERA_ID_BACK;
                            if (bArr4 == null) {
                                obj6 = ConstantsKt.CAMERA_ID_FRONT;
                            }
                        }
                        linkedHashMap.put("has_media_key", obj6);
                        if (c1291466p != null) {
                            Long l = c1291466p.A0A;
                            obj7 = ConstantsKt.CAMERA_ID_BACK;
                            if (l == null) {
                                obj7 = ConstantsKt.CAMERA_ID_FRONT;
                            }
                        }
                        linkedHashMap.put("has_media_key_timestamp", obj7);
                        if (c1291466p == null || c1291466p.A0C == null) {
                            str3 = ConstantsKt.CAMERA_ID_FRONT;
                        }
                        linkedHashMap.put("has_direct_path", str3);
                        c4Hb2.Ck4("mp_media_metadata", linkedHashMap);
                    }

                    @Override // p000X.InterfaceC164187lj
                    public void CFS(C1290466e c1290466e, String str) {
                        C3La c3La;
                        List list;
                        if (c1290466e == null || str != null) {
                            StringBuilder sbA0n = AnonymousClass001.A0n("processed metadata is ");
                            sbA0n.append(c1290466e);
                            String strA0n = C18P.A0n(", errorMsg: ", str, sbA0n);
                            C18960nH.A0E("[MP] MediaManagerProducer", strA0n);
                            InterfaceC877346o interfaceC877346o2 = interfaceC877346o;
                            C4Hb c4Hb2 = c4Hb;
                            InterfaceC90394Jt interfaceC90394Jt22 = interfaceC90394Jt2;
                            Throwable th = new Throwable(strA0n);
                            C66P c66p = C66P.A0B;
                            interfaceC90394Jt22.CMe(c4Hb2, "MediaManagerProducer", th, null);
                            c4Hb2.Ck4("mp_resolution_code", c66p);
                            interfaceC877346o2.onFailure(th);
                            return;
                        }
                        final C66N c66n = this;
                        final InterfaceC877346o interfaceC877346o3 = interfaceC877346o;
                        final C4Hb c4Hb3 = c4Hb;
                        InterfaceC90394Jt interfaceC90394Jt3 = interfaceC90394Jt2;
                        C2CD c2cd2 = ((C46J) c4Hb3).A07;
                        if (!c1290466e.A07) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Required arguments missed: encrypted payload is ");
                            sbA0k.append(c1290466e.A03);
                            sbA0k.append(", receiver fetch cdn uri is ");
                            sbA0k.append(c1290466e.A02);
                            sbA0k.append(", persisted path is ");
                            sbA0k.append(c1290466e.A01);
                            sbA0k.append(", destination uri is ");
                            C18960nH.A0E("[MP] MediaManagerProducer", AnonymousClass001.A0b(c1290466e.A00, sbA0k));
                            Throwable th2 = new Throwable("failed to build e2eeImageRequest");
                            C66P c66p2 = C66P.A0B;
                            interfaceC90394Jt3.CMe(c4Hb3, "MediaManagerProducer", th2, null);
                            c4Hb3.Ck4("mp_resolution_code", c66p2);
                            interfaceC877346o3.onFailure(th2);
                            return;
                        }
                        C1292166w c1292166wA00 = AbstractC1292066v.A00(c1290466e);
                        C1290166a c1290166aA02 = c66n.A01.A02();
                        C2F8 c2f8A02 = C2F8.A02(c2cd2);
                        C1291766s c1291766s = c1290466e.A03;
                        if (c1291766s == null || !c1291766s.A09 || (list = c1291766s.A07) == null) {
                            c3La = null;
                        } else {
                            int i2 = c1291766s.A01;
                            c3La = i2 == -1 ? new C3La(0, Integer.MAX_VALUE) : C3DO.A00(AbstractC12100Xa.A0F(list.subList(0, i2)) - 1);
                        }
                        c2f8A02.A03 = c3La;
                        c2f8A02.A0K = c1290166aA02.A0G;
                        Uri uri2 = c1290466e.A00;
                        if (uri2 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        final C4Hb c50602Ku = new C50602Ku(c4Hb3, new C2L1(uri2, c1290466e.A02, c1290466e.A01, EnumC49252Fb.DYNAMIC, c2f8A02, c1291766s, c1292166wA00, c1290466e.A05));
                        C4L0 c4l0 = new C4L0(interfaceC877346o3, c4Hb3, c50602Ku, c66n) { // from class: X.66x
                            public final C4Hb A00;
                            public final C4Hb A01;
                            public final /* synthetic */ C66N A02;

                            {
                                this.A02 = c66n;
                                this.A00 = c4Hb3;
                                this.A01 = c50602Ku;
                            }

                            @Override // p000X.C4EF
                            public /* bridge */ /* synthetic */ void A05(Object obj, int i22) {
                                this.A00.Ck5(this.A01.Anh());
                                ((C4L0) this).A00.CHQ(obj, i22);
                            }

                            @Override // p000X.C4EF
                            public void A06(Throwable th3) {
                                C24750yX.A0G(th3, 0);
                                this.A00.Ck5(this.A01.Anh());
                                ((C4L0) this).A00.onFailure(th3);
                            }
                        };
                        interfaceC90394Jt3.CMg(c4Hb3, "MediaManagerProducer", null);
                        c66n.A00.CjS(c4l0, c50602Ku);
                    }
                };
                C66R c66r2 = new C66R();
                int i2 = c46j.A06.mValue;
                Iterator<E> it2 = C66S.A00.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it2.next();
                        if (((C66S) next).value == i2) {
                            break;
                        }
                    }
                }
                C66S c66s2 = (C66S) next;
                if (c66s2 == null) {
                    c66s2 = C66S.A05;
                }
                c2f52.A05(uri, c66r2, c66s2, interfaceC164187lj2);
            }
        } finally {
            C2B6.A02();
        }
    }
}
