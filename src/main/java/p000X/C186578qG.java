package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Parcelable;
import android.text.Editable;
import android.text.style.CharacterStyle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8qG */
/* loaded from: classes5.dex */
public final class C186578qG extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f440$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186578qG(Object obj, int i) {
        super(0);
        this.f440$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C0K4 c0k4;
        switch (this.f440$t) {
            case 0:
                InterfaceC22349AkA interfaceC22349AkA = ((C149256xQ) ((C186848qi) this.A00).A07).A0W;
                return new C169927wl(interfaceC22349AkA.AZ5(), interfaceC22349AkA.Ao4(), interfaceC22349AkA.BIw(), interfaceC22349AkA.Amx());
            case 1:
                C140626hx c140626hx = (C140626hx) this.A00;
                return new C166467qJ(c140626hx.AZ5(), C186848qi.A00(c140626hx), c140626hx.BIw(), c140626hx.Ar1(), false);
            case 2:
            case 5:
                C140626hx c140626hx2 = (C140626hx) this.A00;
                InterfaceC22348Ak9 interfaceC22348Ak9Af7 = c140626hx2.Af7();
                return new ANZ(interfaceC22348Ak9Af7, new C168137tj(c140626hx2.AqS(), interfaceC22348Ak9Af7, AbstractC144746pK.A01, 255), C24750yX.A07(((InterfaceC22255Aib) c140626hx2.A08()).BN3()), null, 24, c140626hx2.BIw().A15());
            case 3:
                return ((InterfaceC22255Aib) ((C186848qi) this.A00).A08()).AcV();
            case 4:
            case 6:
                return ((InterfaceC22255Aib) ((C186848qi) this.A00).A08()).Agl();
            case 7:
                C186848qi c186848qi = (C186848qi) this.A00;
                return new C1727885c(AbstractC061004r.A0C(new C0K4[]{((MobileConfigUnsafeContext) c186848qi.A06()).Ac4(36310632781513682L) ? new C149536xs(C1727785b.A00) : null, new C149536xs(new C187258rT(c186848qi, 6))}));
            case 8:
                C140626hx c140626hx3 = (C140626hx) this.A00;
                return new C28449Dau(c140626hx3.AZ5(), C186848qi.A00(c140626hx3), C0RG.A01.intValue() != 0 ? "fullscreen_view" : "bottom_menu", "photo");
            case 9:
                c0k4 = ((C149256xQ) ((C186848qi) this.A00).A07).A0G;
                break;
            case 10:
                return new C1729085o(((C86F) ((C186848qi) this.A00).A07).A02, C0RG.A00);
            case 11:
            case 18:
            case 19:
            case 20:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            default:
                return this.A00;
            case 12:
                AbstractC90674Kz abstractC90674KzBJK = ((C140626hx) this.A00).BJK();
                C24750yX.A0G(abstractC90674KzBJK, 1);
                return abstractC90674KzBJK.A00(68594);
            case 13:
                AbstractC272018e.A05(67895);
                C140626hx c140626hx4 = (C140626hx) this.A00;
                return new C169497w3(c140626hx4.AZ5(), c140626hx4.Ao4(), (InterfaceC22036AeY) ((C149256xQ) c140626hx4.A07).A01().getValue(), c140626hx4.Af7());
            case 14:
                return ((C45761zk) C272118f.A01(16710)).A0B(EnumC34131dQ.A5n, EnumC45771zl.SIZE_32, ((C149256xQ) ((C186848qi) this.A00).A07).Af6().B7P());
            case 15:
                ThreadKey threadKeyBIw = ((C140626hx) this.A00).BIw();
                return (threadKeyBIw.A1F() || threadKeyBIw.A1L() || threadKeyBIw.A11()) ? new AnonymousClass731() : new C169687wN();
            case 16:
                C140626hx c140626hx5 = (C140626hx) this.A00;
                ThreadKey threadKeyBIw2 = c140626hx5.BIw();
                C167567sk c167567sk = new C167567sk(c140626hx5.Ao4(), threadKeyBIw2);
                return threadKeyBIw2.A17() ? new ALA(threadKeyBIw2, c167567sk) : c167567sk;
            case 17:
                return C273318u.A05(((C140626hx) this.A00).AZ5(), 68578);
            case 21:
                c0k4 = ((C86Z) ((C186848qi) this.A00).A08()).A02;
                break;
            case 22:
                C140626hx c140626hx6 = (C140626hx) this.A00;
                C62082rd c62082rdAo0 = c140626hx6.Ao0();
                Context contextAZ5 = c140626hx6.AZ5();
                ThreadKey threadKeyBIw3 = c140626hx6.BIw();
                MailboxThreadSourceKey mailboxThreadSourceKeyAiY = c140626hx6.AiY();
                C149256xQ c149256xQ = (C149256xQ) c140626hx6.A07;
                InterfaceC22349AkA interfaceC22349AkA2 = c149256xQ.A0W;
                FbUserSession fbUserSessionAo4 = interfaceC22349AkA2.Ao4();
                InterfaceC22348Ak9 interfaceC22348Ak9Af72 = c140626hx6.Af7();
                InterfaceC22278Aiy interfaceC22278AiyAqS = interfaceC22349AkA2.AqS();
                InterfaceC147926v3 interfaceC147926v3AyX = interfaceC22349AkA2.AyX();
                boolean zBDt = interfaceC22349AkA2.BDt();
                return new C86H(new C86F(contextAZ5, c62082rdAo0, fbUserSessionAo4, threadKeyBIw3, c149256xQ.BJF(), c140626hx6.Amx(), interfaceC22349AkA2.Ad1(), mailboxThreadSourceKeyAiY, interfaceC22278AiyAqS, interfaceC22348Ak9Af72, interfaceC147926v3AyX, c149256xQ.A0M, zBDt), false);
            case 29:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                c0k4 = ((C149256xQ) ((C186848qi) this.A00).A07).A0L;
                break;
            case 30:
                C186848qi c186848qi2 = (C186848qi) this.A00;
                return C186848qi.A01(EnumC149266xR.A09, new C167337sJ(((C149256xQ) c186848qi2.A07).A0W.Ao4()), new C187258rT(c186848qi2, 28));
            case 31:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new C1726084h(((C140626hx) this.A00).Amx());
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C140626hx c140626hx7 = (C140626hx) this.A00;
                Context contextAZ52 = ((C149256xQ) c140626hx7.A07).A0W.AZ5();
                C4H5 c4h5Adn = c140626hx7.Adn();
                C167657st c167657st = new C167657st(new C21380AKg(c140626hx7.Ao0(), c140626hx7.BIw(), c4h5Adn, c140626hx7.Ar1()), new C21378AKe(c4h5Adn), new C168267tw(c140626hx7.Ao4(), c4h5Adn), new C167397sR(c140626hx7.Azf()));
                C0K4 c0k4AzG = c140626hx7.AzG();
                return new C7t9(contextAZ52, c167657st, c0k4AzG != null ? (InterfaceC22136AgM) c0k4AzG.getValue() : null, null, false, false);
            case 34:
                return new C96S(C186848qi.A00((C186848qi) this.A00), new AnonymousClass853());
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                CharacterStyle characterStyle = C9X5.A01;
                return new C9X5((AnonymousClass713) ((C149256xQ) ((C186848qi) this.A00).A07).AzV().getValue());
            case 36:
                C140626hx c140626hx8 = (C140626hx) this.A00;
                C149256xQ c149256xQ2 = (C149256xQ) c140626hx8.A07;
                MigColorScheme migColorSchemeAf6 = c149256xQ2.Af6();
                InterfaceC22349AkA interfaceC22349AkA3 = c149256xQ2.A0W;
                InterfaceC22348Ak9 interfaceC22348Ak9Af73 = interfaceC22349AkA3.Af7();
                ThreadKey threadKeyBIw4 = c140626hx8.BIw();
                int iA00 = ThreadKey.A00(threadKeyBIw4.A06);
                C145406qe c145406qe = (C145406qe) AbstractC272018e.A05(67608);
                boolean zA1C = threadKeyBIw4.A1C();
                boolean zA15 = threadKeyBIw4.A15();
                C144716pH c144716pH = c149256xQ2.A06;
                EA0 ea0 = c149256xQ2.A0B;
                FbUserSession fbUserSessionAo42 = c140626hx8.Ao4();
                ThreadKey threadKeyBIw5 = interfaceC22349AkA3.BIw();
                C24750yX.A0I(fbUserSessionAo42, threadKeyBIw5);
                return new C85B(fbUserSessionAo42, threadKeyBIw5, c144716pH, null, migColorSchemeAf6, interfaceC22349AkA3.Adn(), c140626hx8.Amx(), new C85A(ea0, (ThreadKey.A0o(threadKeyBIw5) && C18N.A1X(C1CO.A08(), 36311105222544133L)) ? 41 : 6), interfaceC22348Ak9Af73, interfaceC22349AkA3.Ar1(), c145406qe, 1.0f, 120.0f, iA00, false, zA1C, zA15, false, false);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C140626hx c140626hx9 = (C140626hx) this.A00;
                FbUserSession fbUserSessionAo43 = c140626hx9.Ao4();
                C1280361h c1280361h = (C1280361h) AbstractC29061Hl.A06(fbUserSessionAo43, 68560);
                ThreadKey threadKeyBIw6 = c140626hx9.BIw();
                return new ANX(fbUserSessionAo43, threadKeyBIw6, c140626hx9.Af7(), c1280361h.Aid(threadKeyBIw6));
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C86K c86k = (C86K) this.A00;
                return new C131006Ej(Capabilities.A02, c86k.A00, c86k.A01.A00, false, false, false, false);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return ((C86K) this.A00).A02.Azd();
            case 44:
                C77c c77c = (C77c) this.A00;
                return new InterfaceC163057jp(((C130316Be) AbstractC29061Hl.A06(c77c.A00, 68567)).A00(c77c.A01)) { // from class: X.77d
                    public final C130326Bf A00;

                    public C77d(C130326Bf c130326Bf) {
                        C24750yX.A0G(c130326Bf, 1);
                        this.A00 = c130326Bf;
                    }

                    @Override // p000X.InterfaceC163057jp
                    public void CFI(ThreadKey threadKey, InterfaceC164647mX interfaceC164647mX) {
                        VideoAttachment videoAttachment;
                        C130776Dg c130776Dg;
                        Uri uri;
                        AbstractC187598s8 c6fp;
                        List listA0m;
                        String str;
                        InterfaceC164647mX interfaceC164647mX2;
                        if (((AbstractC187088rA) interfaceC164647mX).A0A != null) {
                            interfaceC164647mX.B09(C148626wL.A00);
                            C186408pw c186408pw = (C186408pw) interfaceC164647mX.B09(C1298169g.A00);
                            if (c186408pw == null || (interfaceC164647mX2 = (InterfaceC164647mX) c186408pw.A00) == null || !AbstractC174078Aw.A00(interfaceC164647mX2)) {
                                if (interfaceC164647mX instanceof C5W2) {
                                    C5W2 c5w2 = (C5W2) interfaceC164647mX;
                                    if (c5w2.A04) {
                                        int i = c5w2.A00;
                                        C6FP c6fpA00 = C6DQ.A00(c5w2.A03, i);
                                        if (c6fpA00 != null) {
                                            c6fpA00.A03(c5w2.A08);
                                            int iOrdinal = ((C6DU) AbstractC272018e.A05(69088)).A01(i).ordinal();
                                            if (iOrdinal == 0) {
                                                str = "369239263222822";
                                            } else if (iOrdinal == 1) {
                                                str = "369239343222814";
                                            } else {
                                                if (iOrdinal != 2) {
                                                    throw C18N.A16();
                                                }
                                                str = "369239383222810";
                                            }
                                            c6fpA00.A03 = str;
                                            c6fpA00.A02(((AbstractC187088rA) c5w2).A05);
                                            c6fpA00.A0G = c5w2.A0F;
                                            c6fpA00.A04(c5w2.A0C);
                                            c6fpA00.A0A = c5w2.A0A;
                                            c6fp = c6fpA00;
                                        }
                                    } else if (c5w2.A01 != null) {
                                        return;
                                    }
                                    c6fp = new C113905Vz(c5w2);
                                } else if (interfaceC164647mX instanceof C5WZ) {
                                    C5WZ c5wz = (C5WZ) interfaceC164647mX;
                                    C24750yX.A0G(c5wz, 0);
                                    C118365ha c118365ha = new C118365ha(c5wz);
                                    ImmutableList immutableList = c5wz.A01;
                                    ImmutableList.Builder builder = ImmutableList.builder();
                                    Iterator<E> it = immutableList.iterator();
                                    while (it.hasNext()) {
                                        Photo photo = (Photo) it.next();
                                        String str2 = photo.A0H;
                                        C24750yX.A0C(str2);
                                        if (AbstractC18130li.A0Q(str2)) {
                                            MediaResource mediaResource = photo.A06;
                                            if (mediaResource == null || (uri = mediaResource.A0F) == null) {
                                                String str3 = photo.A0G;
                                                C24750yX.A0C(str3);
                                                if (AbstractC18130li.A0Q(str3)) {
                                                    return;
                                                }
                                                c130776Dg = new C130776Dg(photo);
                                                c130776Dg.A0H = str3;
                                            } else {
                                                c130776Dg = new C130776Dg(photo);
                                                String strValueOf = String.valueOf(uri);
                                                c130776Dg.A0H = strValueOf;
                                                if (strValueOf == null) {
                                                    C2N6.A07(strValueOf, "thumbnailUri");
                                                    throw C0RU.createAndThrow();
                                                }
                                                c130776Dg.A02 = mediaResource.A04;
                                                c130776Dg.A01 = mediaResource.A00;
                                            }
                                            photo = new Photo(c130776Dg);
                                        }
                                        builder.add((Object) photo);
                                    }
                                    ImmutableList immutableListBuild = builder.build();
                                    C24750yX.A0C(immutableListBuild);
                                    c118365ha.A00 = immutableListBuild;
                                    c6fp = c118365ha;
                                } else if (interfaceC164647mX instanceof C113945We) {
                                    C113945We c113945We = (C113945We) interfaceC164647mX;
                                    C24750yX.A0G(c113945We, 0);
                                    VideoAttachment videoAttachment2 = c113945We.A00;
                                    MediaResource mediaResource2 = videoAttachment2.A0E;
                                    ImmutableList immutableListA00 = videoAttachment2.A00();
                                    C24750yX.A0C(immutableListA00);
                                    if (!immutableListA00.isEmpty() || mediaResource2 == null) {
                                        videoAttachment = videoAttachment2;
                                    } else {
                                        C140756iD c140756iD = new C140756iD(videoAttachment2);
                                        Parcelable.Creator creator = VideoDataSource.CREATOR;
                                        C45V c45v = new C45V();
                                        c45v.A03 = mediaResource2.A0G;
                                        c45v.A04 = C4DM.A03;
                                        c140756iD.A00(ImmutableList.m411of((Object) new VideoDataSource(c45v)));
                                        videoAttachment = new VideoAttachment(c140756iD);
                                    }
                                    C130846Do c130846Do = new C130846Do(c113945We);
                                    c130846Do.A00 = videoAttachment2;
                                    c130846Do.A00 = videoAttachment;
                                    c6fp = c130846Do;
                                } else if (interfaceC164647mX instanceof C6BT) {
                                    C6BT c6bt = (C6BT) interfaceC164647mX;
                                    C24750yX.A0G(c6bt, 0);
                                    C130836Dn c130836Dn = new C130836Dn(c6bt);
                                    c130836Dn.A01 = c6bt.A01;
                                    c130836Dn.A00 = c6bt.A00;
                                    c130836Dn.A02 = c6bt.A02;
                                    c130836Dn.A03 = c6bt.A03;
                                    c6fp = c130836Dn;
                                } else {
                                    if (!(interfaceC164647mX instanceof C113935Wc)) {
                                        return;
                                    }
                                    C113935Wc c113935Wc = (C113935Wc) interfaceC164647mX;
                                    C24750yX.A0G(c113935Wc, 0);
                                    c6fp = new C6FP(c113935Wc);
                                }
                                C130326Bf c130326Bf = this.A00;
                                c6fp.A04 = C2ZY.A07;
                                c6fp.A02 = System.currentTimeMillis();
                                if ((c6fp instanceof C130846Do) || (c6fp instanceof C118365ha) || (c6fp instanceof C6FP)) {
                                    c6fp.A01(C6AA.A00, new C6S3(null, 0, 1, null, null, null, null, null, null, null));
                                }
                                InterfaceC164647mX interfaceC164647mXA00 = c6fp.A00();
                                C24750yX.A0G(interfaceC164647mXA00, 0);
                                C02M.A05("PendingMessageDataSource.addMessage", -2082622882);
                                try {
                                    synchronized (c130326Bf.A00) {
                                        List list = c130326Bf.A01;
                                        list.add(0, interfaceC164647mXA00);
                                        listA0m = AbstractC12100Xa.A0m(list);
                                    }
                                    c130326Bf.A09(listA0m);
                                    C02M.A00(236507993);
                                } catch (Throwable th) {
                                    C02M.A00(-2035699352);
                                    throw th;
                                }
                            }
                        }
                    }
                };
            case 45:
                ImmutableMultimap immutableMultimap = ((C170777yA) this.A00).A06;
                ImmutableSet immutableSetKeySet = immutableMultimap.A01.keySet();
                C24750yX.A0C(immutableSetKeySet);
                return AbstractC12100Xa.A0s(immutableSetKeySet, new C170787yB(immutableMultimap));
            case 46:
                Editable editableNewEditable = Editable.Factory.getInstance().newEditable(((EBO) this.A00).getText());
                C24750yX.A0C(editableNewEditable);
                return editableNewEditable;
            case 47:
                return Integer.valueOf(((EBO) this.A00).BCr().A01);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return Integer.valueOf(((EBO) this.A00).BCr().A00);
            case 49:
                final AnonymousClass728 anonymousClass728 = (AnonymousClass728) this.A00;
                return new AbstractC201279go() { // from class: X.729
                    @Override // p000X.AbstractC201279go
                    public void A00() {
                    }

                    @Override // p000X.AbstractC201279go
                    public boolean A01(AnonymousClass724 anonymousClass724) {
                        String str;
                        C24750yX.A0G(anonymousClass724, 0);
                        AnonymousClass728 anonymousClass7282 = anonymousClass728;
                        Editable editable = (Editable) anonymousClass7282.A01.invoke();
                        int iA01 = AnonymousClass001.A01(anonymousClass7282.A03.invoke());
                        int iA012 = AnonymousClass001.A01(anonymousClass7282.A02.invoke());
                        int iOrdinal = anonymousClass724.ordinal();
                        if (iOrdinal == 1) {
                            C24750yX.A0G(editable, 0);
                            str = "*";
                        } else if (iOrdinal == 2) {
                            C24750yX.A0G(editable, 0);
                            str = "_";
                        } else {
                            if (iOrdinal != 3) {
                                return false;
                            }
                            C24750yX.A0G(editable, 0);
                            str = "~";
                        }
                        AbstractC40484JGd.A00(editable, str, iA01, iA012);
                        anonymousClass7282.A04.invoke(editable);
                        return true;
                    }
                };
        }
        return c0k4.getValue();
    }
}
