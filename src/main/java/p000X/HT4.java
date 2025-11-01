package p000X;

import com.facebook.graphql.enums.EnumHelper;
import com.facebook.graphservice.interfaces.FromStringAble;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes8.dex */
public abstract class HT4 extends HTY implements InterfaceC39441nf {
    public HT4(int i, int[] iArr) {
        super(i, iArr);
    }

    public static ImmutableList A08(FromStringAble fromStringAble, ImmutableList immutableList, String str) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            String strAVe = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
            if (str2 == null || (strAVe = fromStringAble.AVe(str, str2)) != null) {
                builderA0x.add((Object) strAVe);
            }
        }
        return builderA0x.build();
    }

    private final synchronized Object A09(int i) {
        Object objA00;
        C0AF c0af;
        objA00 = null;
        if (this.A00 != null && (c0af = (C0AF) A0A(this, 2924562)) != null) {
            objA00 = AbstractC07690Bw.A00(c0af, i);
        }
        return objA00;
    }

    public static final Object A0A(HT4 ht4, int i) {
        int iA0D;
        Object[] objArr = ht4.A00;
        if (objArr == null || (iA0D = ht4.A0D(i)) < 0) {
            return null;
        }
        return objArr[iA0D];
    }

    private final synchronized void A0B(int i, Object obj) {
        if (this.A00 != null) {
            C0AF c0af = (C0AF) A0A(this, 2924562);
            if (c0af == null) {
                c0af = new C0AF(1);
                A0C(this, c0af, 2924562);
            }
            if (obj == null) {
                obj = HTY.A01;
            }
            c0af.A08(i, obj);
        }
    }

    public static final void A0C(HT4 ht4, Object obj, int i) {
        int iA0D;
        Object[] objArr = ht4.A00;
        if (objArr == null || (iA0D = ht4.A0D(i)) < 0) {
            return;
        }
        if (obj == null) {
            obj = HTY.A01;
        }
        objArr[iA0D] = obj;
    }

    public PaginableList A0E(String str, Class cls, int i) {
        int iHashCode = str.hashCode();
        Object objA0A = A0A(this, iHashCode);
        if (objA0A == null) {
            objA0A = getPaginableTreeList(str, cls, i);
            A0C(this, objA0A, iHashCode);
        }
        return (PaginableList) objA0A;
    }

    public final TreeJNI A0F() {
        return A0W(C38192IBd.class, 218251496, -82916268, -1114148932);
    }

    public final TreeJNI A0G() {
        return A0W(C38190IBb.class, -1585369940, -2065767232, -133715013);
    }

    public final TreeJNI A0H() {
        Object objA09 = A09(2039009800);
        if (objA09 == null && getTypeName() != null) {
            try {
                if (getTypeName().hashCode() == 2645995) {
                    objA09 = reinterpret(C23394B6p.class, 516001801);
                }
                A0B(2039009800, objA09);
            } catch (ClassNotFoundException e) {
                throw AnonymousClass001.A0U(e);
            }
        }
        if (objA09 == HTY.A01) {
            return null;
        }
        return (TreeJNI) objA09;
    }

    public final TreeJNI A0I() {
        return A0M(-1628539770, C124755u4.class, 369377121);
    }

    public final TreeJNI A0J(int i, int i2) throws ClassNotFoundException {
        Class cls;
        Object objA09 = A09(i);
        if (objA09 == null) {
            try {
                switch (i2) {
                    case -2078243045:
                        cls = C45943Lmp.class;
                        break;
                    case -2064779922:
                        cls = C45992Lnh.class;
                        break;
                    case -2057368462:
                        cls = C38220ICf.class;
                        break;
                    case -2054124961:
                        cls = I3M.class;
                        break;
                    case -2037301166:
                        cls = IC7.class;
                        break;
                    case -2024399491:
                        cls = IDG.class;
                        break;
                    case -2019110159:
                        cls = C45491Len.class;
                        break;
                    case -1929484751:
                        cls = ICU.class;
                        break;
                    case -1925217936:
                        cls = I4V.class;
                        break;
                    case -1913881023:
                        cls = C31701Er2.class;
                        break;
                    case -1905979780:
                        cls = C38167IAe.class;
                        break;
                    case -1903808448:
                        cls = C46036LoP.class;
                        break;
                    case -1894116553:
                        cls = I4Q.class;
                        break;
                    case -1875613477:
                        cls = ID4.class;
                        break;
                    case -1866683330:
                        cls = C38251IDk.class;
                        break;
                    case -1863107388:
                        cls = C46033LoM.class;
                        break;
                    case -1859669117:
                        cls = IBN.class;
                        break;
                    case -1831253459:
                        cls = C38227ICm.class;
                        break;
                    case -1810271927:
                        cls = C37985I3e.class;
                        break;
                    case -1800817102:
                        cls = IDY.class;
                        break;
                    case -1795234325:
                        cls = C45979LnU.class;
                        break;
                    case -1759375540:
                        cls = C46024LoD.class;
                        break;
                    case -1754298028:
                        cls = C38013I4g.class;
                        break;
                    case -1754135880:
                        cls = IAG.class;
                        break;
                    case -1738953418:
                        cls = I4O.class;
                        break;
                    case -1732035733:
                        cls = BP4.class;
                        break;
                    case -1729839346:
                        cls = C45446Le4.class;
                        break;
                    case -1662728003:
                        cls = I4M.class;
                        break;
                    case -1660159570:
                        cls = ID6.class;
                        break;
                    case -1659328637:
                        cls = C45996Lnl.class;
                        break;
                    case -1637406570:
                        cls = ID9.class;
                        break;
                    case -1620424950:
                        cls = C38221ICg.class;
                        break;
                    case -1604306151:
                        cls = C38001I3u.class;
                        break;
                    case -1603065631:
                        cls = B80.class;
                        break;
                    case -1566116280:
                        cls = C45476LeY.class;
                        break;
                    case -1563793709:
                        cls = C46026LoF.class;
                        break;
                    case -1561012729:
                        cls = IBT.class;
                        break;
                    case -1536400265:
                        cls = I49.class;
                        break;
                    case -1518049806:
                        cls = I4T.class;
                        break;
                    case -1517825949:
                        cls = IA2.class;
                        break;
                    case -1515446839:
                        cls = I4P.class;
                        break;
                    case -1503034778:
                        cls = C38002I3v.class;
                        break;
                    case -1500910584:
                        cls = I3S.class;
                        break;
                    case -1469918945:
                        cls = C46023LoC.class;
                        break;
                    case -1453718477:
                        cls = C38127I8q.class;
                        break;
                    case -1450547345:
                        cls = C23399B6u.class;
                        break;
                    case -1430089002:
                        cls = C38141I9e.class;
                        break;
                    case -1421761676:
                        cls = IBG.class;
                        break;
                    case -1370083306:
                        cls = C45917LmP.class;
                        break;
                    case -1368888522:
                        cls = BP9.class;
                        break;
                    case -1333706087:
                        cls = C37990I3j.class;
                        break;
                    case -1316705347:
                        cls = I4J.class;
                        break;
                    case -1312993960:
                        cls = I40.class;
                        break;
                    case -1308276365:
                        cls = C38009I4c.class;
                        break;
                    case -1240874203:
                        cls = I44.class;
                        break;
                    case -1235561061:
                        cls = I4Z.class;
                        break;
                    case -1224713448:
                        cls = C46016Lo5.class;
                        break;
                    case -1190212546:
                        cls = C23869BOw.class;
                        break;
                    case -1188209066:
                        cls = I4X.class;
                        break;
                    case -1173390614:
                        cls = C37994I3n.class;
                        break;
                    case -1161169039:
                        cls = IAF.class;
                        break;
                    case -1117793067:
                        cls = IDA.class;
                        break;
                    case -1078298036:
                        cls = I9S.class;
                        break;
                    case -1068275742:
                        cls = C45487Lej.class;
                        break;
                    case -1028067872:
                        cls = C46000Lnp.class;
                        break;
                    case -1014582972:
                        cls = I92.class;
                        break;
                    case -1010160424:
                        cls = I4L.class;
                        break;
                    case -1008644242:
                        cls = I46.class;
                        break;
                    case -1005628240:
                        cls = IB6.class;
                        break;
                    case -952011518:
                        cls = IA3.class;
                        break;
                    case -942476090:
                        cls = ICI.class;
                        break;
                    case -910949838:
                        cls = C45472LeU.class;
                        break;
                    case -880022907:
                        cls = C38006I3z.class;
                        break;
                    case -878519336:
                        cls = C38130I8t.class;
                        break;
                    case -878133257:
                        cls = I3I.class;
                        break;
                    case -875197257:
                        cls = I4C.class;
                        break;
                    case -871249196:
                        cls = C23871BOy.class;
                        break;
                    case -849872429:
                        cls = C45494Leq.class;
                        break;
                    case -830474888:
                        cls = C46038LoR.class;
                        break;
                    case -813644724:
                        cls = C38012I4f.class;
                        break;
                    case -739778858:
                        cls = C38146I9j.class;
                        break;
                    case -735820653:
                        cls = C45468LeQ.class;
                        break;
                    case -718088763:
                        cls = IA9.class;
                        break;
                    case -717154134:
                        cls = I4A.class;
                        break;
                    case -717077272:
                        cls = C45984LnZ.class;
                        break;
                    case -716860745:
                        cls = I4N.class;
                        break;
                    case -708877377:
                        cls = C37988I3h.class;
                        break;
                    case -693722972:
                        cls = I4S.class;
                        break;
                    case -687358097:
                        cls = C45947Lmt.class;
                        break;
                    case -675184190:
                        cls = C38007I4a.class;
                        break;
                    case -667830291:
                        cls = IAO.class;
                        break;
                    case -634042555:
                        cls = C45483Lef.class;
                        break;
                    case -633919572:
                        cls = C37998I3r.class;
                        break;
                    case -619497251:
                        cls = C45444Le2.class;
                        break;
                    case -613947835:
                        cls = IA1.class;
                        break;
                    case -597207135:
                        cls = I4D.class;
                        break;
                    case -575984748:
                        cls = IDE.class;
                        break;
                    case -562846282:
                        cls = IDC.class;
                        break;
                    case -561280061:
                        cls = C38247IDg.class;
                        break;
                    case -559877724:
                        cls = C45930Lmc.class;
                        break;
                    case -546348433:
                        cls = C37989I3i.class;
                        break;
                    case -523897260:
                        cls = C45958Ln9.class;
                        break;
                    case -517581164:
                        cls = C38189IBa.class;
                        break;
                    case -510784380:
                        cls = I4K.class;
                        break;
                    case -510131583:
                        cls = C45975LnQ.class;
                        break;
                    case -498784907:
                        cls = IA0.class;
                        break;
                    case -498669657:
                        cls = C38004I3x.class;
                        break;
                    case -487581838:
                        cls = I41.class;
                        break;
                    case -472636032:
                        cls = C37992I3l.class;
                        break;
                    case -466266890:
                        cls = IDM.class;
                        break;
                    case -429050122:
                        cls = I4G.class;
                        break;
                    case -403440481:
                        cls = C37997I3q.class;
                        break;
                    case -390075084:
                        cls = SDA.class;
                        break;
                    case -388179970:
                        cls = I3V.class;
                        break;
                    case -341833847:
                        cls = C31696Eqx.class;
                        break;
                    case -302753489:
                        cls = C23392B6n.class;
                        break;
                    case -270465510:
                        cls = C45451Le9.class;
                        break;
                    case -267821038:
                        cls = I45.class;
                        break;
                    case -261334881:
                        cls = C45929Lmb.class;
                        break;
                    case -249277202:
                        cls = I3W.class;
                        break;
                    case -235391489:
                        cls = C45935Lmh.class;
                        break;
                    case -231024740:
                        cls = C45481Led.class;
                        break;
                    case -207146342:
                        cls = C45448Le6.class;
                        break;
                    case -191180958:
                        cls = C46020Lo9.class;
                        break;
                    case -185049991:
                        cls = I4W.class;
                        break;
                    case -181129803:
                        cls = I4Y.class;
                        break;
                    case -178893102:
                        cls = I3Y.class;
                        break;
                    case -168947039:
                        cls = IAE.class;
                        break;
                    case -168658699:
                        cls = C38187IAy.class;
                        break;
                    case -112591506:
                        cls = I3P.class;
                        break;
                    case -88303303:
                        cls = C45988Lnd.class;
                        break;
                    case -79869103:
                        cls = IBK.class;
                        break;
                    case -197377:
                        cls = IB2.class;
                        break;
                    case 8946366:
                        cls = C45949Lmv.class;
                        break;
                    case 41959267:
                        cls = C38011I4e.class;
                        break;
                    case 43479978:
                        cls = C38174IAl.class;
                        break;
                    case 55727812:
                        cls = I4B.class;
                        break;
                    case 65064496:
                        cls = C46008Lnx.class;
                        break;
                    case 66614653:
                        cls = I3Z.class;
                        break;
                    case 88047492:
                        cls = C45459LeH.class;
                        break;
                    case 98567921:
                        cls = I3U.class;
                        break;
                    case 113063561:
                        cls = C99784lH.class;
                        break;
                    case 156893355:
                        cls = B81.class;
                        break;
                    case 167160511:
                        cls = C45455LeD.class;
                        break;
                    case 168708884:
                        cls = C56544SDi.class;
                        break;
                    case 172983857:
                        cls = C37991I3k.class;
                        break;
                    case 189942143:
                        cls = IDJ.class;
                        break;
                    case 201714331:
                        cls = SCt.class;
                        break;
                    case 209536142:
                        cls = IC2.class;
                        break;
                    case 250167126:
                        cls = IAS.class;
                        break;
                    case 254825634:
                        cls = I4U.class;
                        break;
                    case 261424452:
                        cls = C37993I3m.class;
                        break;
                    case 267063889:
                        cls = IBQ.class;
                        break;
                    case 273585968:
                        cls = Ln2.class;
                        break;
                    case 274333477:
                        cls = C45980LnV.class;
                        break;
                    case 276312795:
                        cls = C45498Leu.class;
                        break;
                    case 289198793:
                        cls = I3X.class;
                        break;
                    case 308557206:
                        cls = ID2.class;
                        break;
                    case 332146597:
                        cls = C46010Lnz.class;
                        break;
                    case 340914866:
                        cls = C45453LeB.class;
                        break;
                    case 375122726:
                        cls = C37981I3a.class;
                        break;
                    case 396921940:
                        cls = C45993Lni.class;
                        break;
                    case 400744973:
                        cls = C46009Lny.class;
                        break;
                    case 418202303:
                        cls = LmL.class;
                        break;
                    case 418480368:
                        cls = C38152I9p.class;
                        break;
                    case 423994065:
                        cls = C38207IBs.class;
                        break;
                    case 462423341:
                        cls = C45500Lew.class;
                        break;
                    case 479465295:
                        cls = I3O.class;
                        break;
                    case 487954715:
                        cls = C99494ko.class;
                        break;
                    case 516001801:
                        cls = C23394B6p.class;
                        break;
                    case 522486687:
                        cls = C38259IDs.class;
                        break;
                    case 551248069:
                        cls = IBB.class;
                        break;
                    case 555111767:
                        cls = IDN.class;
                        break;
                    case 561485201:
                        cls = I3Q.class;
                        break;
                    case 598283270:
                        cls = C46042LoV.class;
                        break;
                    case 609878843:
                        cls = C46035LoO.class;
                        break;
                    case 613254091:
                        cls = C37996I3p.class;
                        break;
                    case 615152216:
                        cls = C37984I3d.class;
                        break;
                    case 629315294:
                        cls = I4H.class;
                        break;
                    case 638546749:
                        cls = C38165IAc.class;
                        break;
                    case 650091212:
                        cls = C37986I3f.class;
                        break;
                    case 661837268:
                        cls = I48.class;
                        break;
                    case 672632885:
                        cls = C38010I4d.class;
                        break;
                    case 676099150:
                        cls = I4F.class;
                        break;
                    case 683090785:
                        cls = C38008I4b.class;
                        break;
                    case 693675366:
                        cls = C38000I3t.class;
                        break;
                    case 736683160:
                        cls = C46003Lns.class;
                        break;
                    case 743457060:
                        cls = C45976LnR.class;
                        break;
                    case 754339802:
                        cls = C37999I3s.class;
                        break;
                    case 780772754:
                        cls = C31700Er1.class;
                        break;
                    case 788792266:
                        cls = C38214IBz.class;
                        break;
                    case 800659572:
                        cls = I4E.class;
                        break;
                    case 819094042:
                        cls = I42.class;
                        break;
                    case 829648844:
                        cls = C23395B6q.class;
                        break;
                    case 836039204:
                        cls = I47.class;
                        break;
                    case 842839933:
                        cls = I43.class;
                        break;
                    case 845015008:
                        cls = I4I.class;
                        break;
                    case 860570050:
                        cls = C38003I3w.class;
                        break;
                    case 861301784:
                        cls = C38171IAi.class;
                        break;
                    case 887449110:
                        cls = C38158I9v.class;
                        break;
                    case 944864869:
                        cls = I3L.class;
                        break;
                    case 950645398:
                        cls = I9H.class;
                        break;
                    case 982179812:
                        cls = C45987Lnc.class;
                        break;
                    case 1012555557:
                        cls = C37983I3c.class;
                        break;
                    case 1023914967:
                        cls = C37987I3g.class;
                        break;
                    case 1026760416:
                        cls = C46017Lo6.class;
                        break;
                    case 1027214255:
                        cls = IAY.class;
                        break;
                    case 1102359937:
                        cls = SCx.class;
                        break;
                    case 1106059247:
                        cls = C45915LmN.class;
                        break;
                    case 1133398482:
                        cls = C45435Ldt.class;
                        break;
                    case 1136913380:
                        cls = C37982I3b.class;
                        break;
                    case 1160954853:
                        cls = C45970LnL.class;
                        break;
                    case 1164742168:
                        cls = I3K.class;
                        break;
                    case 1194244166:
                        cls = C38183IAu.class;
                        break;
                    case 1219395853:
                        cls = IAW.class;
                        break;
                    case 1233602627:
                        cls = I9C.class;
                        break;
                    case 1237397376:
                        cls = IBD.class;
                        break;
                    case 1274318645:
                        cls = IDP.class;
                        break;
                    case 1300301593:
                        cls = C38218ICd.class;
                        break;
                    case 1311328100:
                        cls = IC4.class;
                        break;
                    case 1311770078:
                        cls = C37995I3o.class;
                        break;
                    case 1329759987:
                        cls = ICA.class;
                        break;
                    case 1330941324:
                        cls = C38175IAm.class;
                        break;
                    case 1339965299:
                        cls = IC5.class;
                        break;
                    case 1343275932:
                        cls = I3R.class;
                        break;
                    case 1363505257:
                        cls = I3N.class;
                        break;
                    case 1367251747:
                        cls = C38005I3y.class;
                        break;
                    case 1383334962:
                        cls = C46039LoS.class;
                        break;
                    case 1385646694:
                        cls = I4R.class;
                        break;
                    case 1388533533:
                        cls = C46015Lo4.class;
                        break;
                    default:
                        throw new ClassNotFoundException(AbstractC10760Rg.A0V("Unexpected type tag: ", i2));
                }
                objA09 = reinterpret(cls, i2);
                A0B(i, objA09);
            } catch (ClassNotFoundException e) {
                throw AnonymousClass001.A0U(e);
            }
        }
        TreeJNI treeJNI = objA09 == HTY.A01 ? null : (TreeJNI) objA09;
        Preconditions.checkNotNull(treeJNI);
        return treeJNI;
    }

    @NeverInline
    public final TreeJNI A0K(int i, Class cls, int i2) {
        Object objA09 = A09(i);
        if (objA09 == null) {
            objA09 = reinterpret(cls, i2);
            A0B(i, objA09);
        }
        if (objA09 == HTY.A01) {
            return null;
        }
        return (TreeJNI) objA09;
    }

    public final TreeJNI A0L(int i, Class cls, int i2) {
        Object objA0A = A0A(this, i);
        if (objA0A == null) {
            objA0A = getTree(i, cls, i2);
            A0C(this, objA0A, i);
        }
        if (objA0A == HTY.A01) {
            return null;
        }
        return (TreeJNI) objA0A;
    }

    @NeverInline
    public final TreeJNI A0M(int i, Class cls, int i2) {
        TreeJNI treeJNIA0K = A0K(i, cls, i2);
        if (treeJNIA0K != null) {
            return treeJNIA0K;
        }
        Preconditions.checkNotNull(treeJNIA0K);
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public final TreeJNI A0N(Class cls, int i) {
        return A0W(cls, -1523389916, 2645995, i);
    }

    @NeverInline
    public final TreeJNI A0O(Class cls, int i) {
        return A0L(-816631278, cls, i);
    }

    public final TreeJNI A0P(Class cls, int i) {
        return A0L(1782764648, cls, i);
    }

    public final TreeJNI A0Q(Class cls, int i) {
        return A0L(110371416, cls, i);
    }

    public final TreeJNI A0R(Class cls, int i) {
        return A0L(100313435, cls, i);
    }

    public final TreeJNI A0S(Class cls, int i) {
        return A0L(883555422, cls, i);
    }

    @NeverInline
    public final TreeJNI A0T(Class cls, int i) {
        return A0L(3386882, cls, i);
    }

    public final TreeJNI A0U(Class cls, int i) {
        return A0L(3433103, cls, i);
    }

    public final TreeJNI A0V(Class cls, int i) {
        return A0L(3599307, cls, i);
    }

    public final TreeJNI A0W(Class cls, int i, int i2, int i3) {
        Object objA09 = A09(i);
        if (objA09 == null && getTypeName() != null) {
            if (getTypeName().hashCode() == i2) {
                objA09 = reinterpret(cls, i3);
            }
            A0B(i, objA09);
        }
        if (objA09 == HTY.A01) {
            return null;
        }
        return (TreeJNI) objA09;
    }

    public final TreeJNI A0X(Class cls, String str, int i, int i2) {
        Object objA09 = A09(i);
        if (objA09 == null) {
            if (fulfillsType(str)) {
                objA09 = reinterpret(cls, i2);
            }
            A0B(i, objA09);
        }
        if (objA09 == HTY.A01) {
            return null;
        }
        return (TreeJNI) objA09;
    }

    public final ImmutableList A0Y(int i) {
        Object objA0A = A0A(this, i);
        if (objA0A == null) {
            objA0A = getIntList(i);
            A0C(this, objA0A, i);
        }
        return (ImmutableList) objA0A;
    }

    public final ImmutableList A0Z(int i) {
        Object objA0A = A0A(this, i);
        if (objA0A == null) {
            objA0A = getStringList(i);
            A0C(this, objA0A, i);
        }
        return (ImmutableList) objA0A;
    }

    public final ImmutableList A0a(int i, Class cls) {
        return A0c(104993457, cls, i);
    }

    public final ImmutableList A0b(int i, Class cls) {
        return A0c(96356950, cls, i);
    }

    public final ImmutableList A0c(int i, Class cls, int i2) {
        Object objA0A = A0A(this, i);
        if (objA0A == null) {
            objA0A = getTreeList(i, cls, i2);
            A0C(this, objA0A, i);
        }
        return (ImmutableList) objA0A;
    }

    public final ImmutableList A0d(FromStringAble fromStringAble, String str, int i) {
        Object objA0A = A0A(this, i);
        if (objA0A == null) {
            objA0A = A08(fromStringAble, getStringList(i), str);
            A0C(this, objA0A, i);
        }
        if (objA0A instanceof ImmutableList) {
            ImmutableList immutableList = (ImmutableList) objA0A;
            if (!immutableList.isEmpty() && (C18N.A0p(immutableList) instanceof String)) {
                objA0A = A08(fromStringAble, immutableList, str);
                A0C(this, objA0A, i);
            }
        }
        return (ImmutableList) objA0A;
    }

    public final ImmutableList A0e(Enum r4, int i) {
        Object objA0A = A0A(this, i);
        if (objA0A == null) {
            objA0A = AbstractC121845oS.A00(getStringList(i), r4);
            A0C(this, objA0A, i);
        }
        if (objA0A instanceof ImmutableList) {
            ImmutableList immutableList = (ImmutableList) objA0A;
            if (!immutableList.isEmpty() && (immutableList.get(0) instanceof String)) {
                objA0A = AbstractC121845oS.A00(immutableList, r4);
                A0C(this, objA0A, i);
            }
        }
        return (ImmutableList) objA0A;
    }

    public final Enum A0f(Enum r2) {
        return A0h(r2, -892481550);
    }

    public final Enum A0g(Enum r2) {
        return A0h(r2, 3575610);
    }

    public final Enum A0h(Enum r3, int i) {
        Object objA0A = A0A(this, i);
        if (objA0A == null) {
            objA0A = EnumHelper.A00(getString(i), r3);
            A0C(this, objA0A, i);
        }
        if (objA0A instanceof String) {
            objA0A = EnumHelper.A00((String) objA0A, r3);
            A0C(this, objA0A, i);
        }
        return (Enum) objA0A;
    }

    public final String A0i() {
        return A0t(-2060497896);
    }

    @NeverInline
    public final String A0j() {
        return A0t(-1724546052);
    }

    public final String A0k() {
        return A0t(3556653);
    }

    public final String A0l() {
        return A0t(3373707);
    }

    public final String A0m() {
        return A0t(3355);
    }

    public final String A0n() {
        return A0t(116076);
    }

    public final String A0o() {
        return A0t(116079);
    }

    @NeverInline
    public final String A0p() {
        return A0t(954925063);
    }

    @NeverInline
    public final String A0q() {
        return A0t(110371416);
    }

    public final String A0r() {
        return A0t(111972721);
    }

    public final String A0s() {
        return A0t(102727412);
    }

    public final String A0t(int i) {
        Object objA0A = A0A(this, i);
        if (objA0A == null) {
            objA0A = getString(i);
            A0C(this, objA0A, i);
        }
        if (objA0A == HTY.A01) {
            return null;
        }
        return (String) objA0A;
    }

    public final String A0u(FromStringAble fromStringAble, String str) {
        return A0v(fromStringAble, str, 3575610);
    }

    public final String A0v(FromStringAble fromStringAble, String str, int i) {
        String strAVe;
        Object objA0A = A0A(this, i);
        if (objA0A == null) {
            String string = getString(i);
            strAVe = string != null ? fromStringAble.AVe(str, string) : "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
            A0C(this, strAVe, i);
            return strAVe;
        }
        if (objA0A instanceof String) {
            String str2 = (String) objA0A;
            strAVe = str2 != null ? fromStringAble.AVe(str, str2) : "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
            objA0A = strAVe;
            A0C(this, strAVe, i);
            if (strAVe == null) {
                return null;
            }
        }
        return objA0A.toString();
    }
}
