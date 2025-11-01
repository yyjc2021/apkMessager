package p000X;

import android.content.SharedPreferences;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import com.facebook.cameracore.ardelivery.effectmetadatamanager.models.EffectAssetMetadata;
import com.facebook.cameracore.ardelivery.effectmetadatamanager.models.EffectAssetMetadataCompletionCallback;
import com.facebook.cameracore.ardelivery.effectmetadatamanager.models.EffectAssetMetadataWithLastFetchTimestamp;
import com.facebook.cameracore.ardelivery.model.ARCapabilityMinVersionModeling;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import com.facebook.cameracore.ardelivery.model.XplatAssetType;
import com.facebook.cameracore.ardelivery.xplat.modelmanager.versionfetcher.ARDRemoteModelVersionFetcher;
import com.facebook.cameracore.ardelivery.xplat.modelmanager.versionfetcher.XplatModelVersionResponse;
import com.facebook.cameracore.ardelivery.xplat.modelmanager.versionfetcher.XplatRemoteModelVersionFetchCompletionCallback;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Nn3, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49379Nn3 implements InterfaceC162207iM {

    /* renamed from: $t */
    public final int f2889$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C49379Nn3(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2889$t = i;
        this.A03 = obj3;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = obj4;
    }

    @Override // p000X.InterfaceC162207iM
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
        InterfaceC50456OTm interfaceC50456OTm;
        IllegalStateException illegalStateExceptionA0P;
        String strA1J;
        InterfaceC50673OcR interfaceC50673OcR;
        InterfaceC50801OeV interfaceC50801OeVAaT;
        ArrayList arrayListA0t;
        ArrayList arrayListA0t2;
        ArrayList arrayListA0t3;
        Object[] objArr;
        String str;
        String str2;
        switch (this.f2889$t) {
            case 0:
                if (interfaceC50532OXf == null || (interfaceC50673OcR = (InterfaceC50673OcR) interfaceC50532OXf.BAr()) == null || (interfaceC50801OeVAaT = interfaceC50673OcR.AaT()) == null || interfaceC50801OeVAaT.BFX() != EnumC46638MIu.SUCCESS) {
                    C99444kj c99444kj = (C99444kj) this.A03;
                    C99434ki c99434ki = c99444kj.A02;
                    String str3 = c99444kj.A04;
                    EnumC99524kr enumC99524kr = EnumC99524kr.A03;
                    ContactEntryModel contactEntryModel = (ContactEntryModel) this.A01;
                    String str4 = contactEntryModel.A04;
                    List listA0m = AbstractC12100Xa.A0m(AbstractC100254m8.A06(contactEntryModel.A00).keySet());
                    Integer num = C0RG.A00;
                    NMS.A00(enumC99524kr, (EnumC46598MHg) this.A02, c99434ki, null, num, num, C0RG.A0C, str3, str4, null, listA0m);
                    return;
                }
                C99444kj c99444kj2 = (C99444kj) this.A03;
                C99434ki c99434ki2 = c99444kj2.A02;
                String str5 = c99444kj2.A04;
                EnumC99524kr enumC99524kr2 = EnumC99524kr.A03;
                ContactEntryModel contactEntryModel2 = (ContactEntryModel) this.A01;
                NMS.A02(enumC99524kr2, (EnumC46598MHg) this.A02, c99434ki2, null, C0RG.A0C, str5, contactEntryModel2.A04, AbstractC12100Xa.A0m(AbstractC100254m8.A06(contactEntryModel2.A00).keySet()), interfaceC50801OeVAaT.BE1());
                ImmutableList immutableListAiR = interfaceC50801OeVAaT.AiR();
                ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListAiR);
                Iterator<E> it = immutableListAiR.iterator();
                while (it.hasNext()) {
                    InterfaceC50831Oez interfaceC50831Oez = (InterfaceC50831Oez) it.next();
                    C24750yX.A0F(interfaceC50831Oez);
                    ContactValuesModel contactValuesModel = new ContactValuesModel(interfaceC50831Oez.AlW(), interfaceC50831Oez.AqF(), interfaceC50831Oez.Anw(), null, interfaceC50831Oez.AY3(), interfaceC50831Oez.AY5(), interfaceC50831Oez.AY7(), interfaceC50831Oez.AXv(), interfaceC50831Oez.AXx(), interfaceC50831Oez.AXz(), interfaceC50831Oez.AY1(), interfaceC50831Oez.B6j(), interfaceC50831Oez.BGB(), interfaceC50831Oez.BI5(), interfaceC50831Oez.BI7(), interfaceC50831Oez.BI9(), interfaceC50831Oez.BIB(), interfaceC50831Oez.BID(), interfaceC50831Oez.BIF(), interfaceC50831Oez.BIH(), interfaceC50831Oez.Agq(), null);
                    C99424kh c99424kh = c99444kj2.A01;
                    C28471Ev c28471Ev = AbstractC99644l3.A0R;
                    InterfaceC90164Io interfaceC90164Io = c99424kh.A00;
                    C1DO c1do = C1DO.A0A;
                    String strA03 = interfaceC90164Io.AcC(c28471Ev, c1do) ? C99444kj.A03(interfaceC50831Oez.AlX(), interfaceC50831Oez.B5J(), interfaceC50831Oez.Axi()) : interfaceC50831Oez.AmO();
                    InterfaceC90164Io interfaceC90164Io2 = c99424kh.A00;
                    String string = null;
                    String strAlX = interfaceC90164Io2.AcC(c28471Ev, c1do) ? interfaceC50831Oez.AlX() : null;
                    String strB5J = interfaceC90164Io2.AcC(c28471Ev, c1do) ? interfaceC50831Oez.B5J() : null;
                    String strAxi = interfaceC90164Io2.AcC(c28471Ev, c1do) ? interfaceC50831Oez.Axi() : null;
                    int iBMK = interfaceC50831Oez.BMK();
                    Integer numValueOf = Integer.valueOf(iBMK);
                    if (iBMK != 0 && numValueOf != null) {
                        string = numValueOf.toString();
                    }
                    arrayListA1R.add(new ContactEntryModel(contactValuesModel, null, EnumC99904lX.A03, strA03, string, null, strAxi, strB5J, strAlX));
                }
                ((OTI) this.A00).BzR(arrayListA1R, interfaceC50801OeVAaT.BE1());
                return;
            case 1:
                C24750yX.A0G(interfaceC50532OXf, 0);
                Object objBAr = interfaceC50532OXf.BAr();
                if (objBAr == null) {
                    interfaceC50456OTm = (InterfaceC50456OTm) this.A01;
                    illegalStateExceptionA0P = AnonymousClass001.A0P("server response is null");
                } else {
                    Object obj = (InterfaceC50649Oc3) objBAr;
                    if (obj == null) {
                        return;
                    }
                    ImmutableList immutableListA0x = AbstractC165607oQ.A0x((HT4) obj, C45475LeX.class, -1349697730, 2061381839);
                    if (!immutableListA0x.isEmpty()) {
                        MYG myg = (MYG) this.A03;
                        SharedPreferences.Editor editorEdit = myg.A02.edit();
                        C4GG c4ggA0e = C18N.A0e(immutableListA0x);
                        while (c4ggA0e.hasNext()) {
                            HT4 ht4 = (HT4) ((InterfaceC50648Oc2) c4ggA0e.next());
                            Object obj2 = (InterfaceC50647Oc1) ht4.A0T(C45474LeW.class, -319875709);
                            if (obj2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            Object obj3 = (InterfaceC50646Oc0) ((HT4) obj2).A0L(297668752, C45473LeV.class, -858115346);
                            if (obj3 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            InterfaceC50819Oen interfaceC50819Oen = (InterfaceC50819Oen) AbstractC165607oQ.A0H((HT4) obj3, C45487Lej.class, 1087676250, 1653396597);
                            InterfaceC50827Oev interfaceC50827OevB49 = interfaceC50819Oen.B49();
                            if (interfaceC50827OevB49 == null) {
                                interfaceC50456OTm = (InterfaceC50456OTm) this.A01;
                                illegalStateExceptionA0P = AnonymousClass001.A0P("parsing error: packaged file is null");
                            } else {
                                MIV mivAfe = interfaceC50827OevB49.Afe();
                                if (mivAfe == null) {
                                    interfaceC50456OTm = (InterfaceC50456OTm) this.A01;
                                    illegalStateExceptionA0P = AnonymousClass001.A0P("parsing error: compression type is null");
                                } else {
                                    InterfaceC50647Oc1 interfaceC50647Oc1 = (InterfaceC50647Oc1) ht4.A0T(C45474LeW.class, -319875709);
                                    if (interfaceC50647Oc1 == null || (strA1J = AbstractC36435HSq.A1J(interfaceC50647Oc1)) == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    String id = interfaceC50819Oen.getId();
                                    if (id == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    String strAd3 = interfaceC50827OevB49.Ad3();
                                    if (strAd3 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    String uri = interfaceC50827OevB49.getUri();
                                    if (uri == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    ImmutableList immutableListAe4 = interfaceC50819Oen.Ae4();
                                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                                    C4GG c4ggA0e2 = C18N.A0e(immutableListAe4);
                                    while (c4ggA0e2.hasNext()) {
                                        InterfaceC50787OeH interfaceC50787OeH = (InterfaceC50787OeH) c4ggA0e2.next();
                                        String strAe5 = interfaceC50787OeH.Ae5();
                                        if (strAe5 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        VersionedCapability versionedCapabilityFromServerValue = VersionedCapability.fromServerValue(strAe5);
                                        if (versionedCapabilityFromServerValue == null) {
                                            throw AnonymousClass001.A0P("Unsupported capability");
                                        }
                                        builderA0x.add((Object) new ARCapabilityMinVersionModeling(versionedCapabilityFromServerValue, interfaceC50787OeH.B0V()));
                                    }
                                    ImmutableList immutableListA01 = C1C4.A01(builderA0x);
                                    String filename = interfaceC50827OevB49.getFilename();
                                    if (filename == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    long jAon = interfaceC50827OevB49.Aon();
                                    String strAyE = interfaceC50827OevB49.AyE();
                                    if (strAyE == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    int value = XplatAssetType.AREffect.getValue();
                                    int i = ARRequestAsset.CompressionMethod.toXplatCompressionType(ARRequestAsset.CompressionMethod.fromString(mivAfe.name())).mCppValue;
                                    String strAxn = interfaceC50819Oen.Axn();
                                    if (strAxn == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    EffectAssetMetadataWithLastFetchTimestamp effectAssetMetadataWithLastFetchTimestamp = new EffectAssetMetadataWithLastFetchTimestamp(new EffectAssetMetadata(strA1J, id, strAd3, uri, immutableListA01, filename, jAon, strAyE, value, i, strAxn), myg.A04.now());
                                    ((List) this.A02).add(effectAssetMetadataWithLastFetchTimestamp.assetMetadata);
                                    myg.A08.put(strA1J, effectAssetMetadataWithLastFetchTimestamp);
                                    editorEdit.putString(strA1J, myg.A07.A09(effectAssetMetadataWithLastFetchTimestamp, effectAssetMetadataWithLastFetchTimestamp.getClass()));
                                }
                            }
                        }
                        editorEdit.apply();
                        NCB ncb = (NCB) this.A00;
                        List list = (List) this.A02;
                        C24750yX.A0G(list, 0);
                        boolean zIsEmpty = list.isEmpty();
                        EffectAssetMetadataCompletionCallback effectAssetMetadataCompletionCallback = ncb.A00;
                        if (zIsEmpty) {
                            effectAssetMetadataCompletionCallback.onFail("result list is empty");
                            return;
                        } else {
                            effectAssetMetadataCompletionCallback.onSuccess((EffectAssetMetadata) list.get(0));
                            return;
                        }
                    }
                    interfaceC50456OTm = (InterfaceC50456OTm) this.A01;
                    illegalStateExceptionA0P = AnonymousClass001.A0P("list is empty");
                }
                interfaceC50456OTm.BUl(illegalStateExceptionA0P);
                return;
            case 2:
                if ((interfaceC50532OXf != null ? interfaceC50532OXf.BAr() : null) != null) {
                    Object objBAr2 = interfaceC50532OXf.BAr();
                    C24750yX.A0F(objBAr2);
                    ImmutableList immutableListAvk = ((InterfaceC50690Oci) objBAr2).Avk();
                    if (immutableListAvk.size() != ((List) this.A01).size()) {
                        C18960nH.A0P(ARDRemoteModelVersionFetcher.TAG, "# of models requested and received are different. requested %s. received %s", (List) this.A02, immutableListAvk);
                    }
                    arrayListA0t = AnonymousClass001.A0t();
                    arrayListA0t2 = AnonymousClass001.A0t();
                    arrayListA0t3 = AnonymousClass001.A0t();
                    C4GG c4ggA0e3 = C18N.A0e(immutableListAvk);
                    while (c4ggA0e3.hasNext()) {
                        InterfaceC50802OeW interfaceC50802OeW = (InterfaceC50802OeW) c4ggA0e3.next();
                        if (interfaceC50802OeW.BLL() == null) {
                            objArr = new Object[]{interfaceC50802OeW};
                            str = "Capability type is null. This should never happen. data: %s";
                        } else {
                            EnumC46645MJb enumC46645MJbBLL = interfaceC50802OeW.BLL();
                            C24750yX.A0F(enumC46645MJbBLL);
                            VersionedCapability versionedCapabilityFromServerValue2 = VersionedCapability.fromServerValue(enumC46645MJbBLL.name());
                            if (versionedCapabilityFromServerValue2 == null) {
                                objArr = new Object[]{interfaceC50802OeW.BLL()};
                                str = "Not able to convert to VersionedCapability. This should never happen. type: %s";
                            } else {
                                arrayListA0t.add(versionedCapabilityFromServerValue2);
                                AnonymousClass001.A1J(arrayListA0t3, interfaceC50802OeW.getVersion());
                                arrayListA0t2.add(Boolean.valueOf(((ARDRemoteModelVersionFetcher) this.A03).forceDownloadFlagHandler.AEp(versionedCapabilityFromServerValue2, interfaceC50802OeW.ApM())));
                            }
                        }
                        C18960nH.A0P(ARDRemoteModelVersionFetcher.TAG, str, objArr);
                    }
                    break;
                } else {
                    str2 = "graphql response is empty";
                    C18960nH.A0G(ARDRemoteModelVersionFetcher.TAG, "graphql response is empty");
                    ((XplatRemoteModelVersionFetchCompletionCallback) this.A00).onFailure(str2);
                    return;
                }
            default:
                C24750yX.A0F(interfaceC50532OXf);
                Object objBAr3 = interfaceC50532OXf.BAr();
                if (objBAr3 != null) {
                    InterfaceC50695Ocn interfaceC50695Ocn = (InterfaceC50695Ocn) objBAr3;
                    if (interfaceC50695Ocn.AYU() != null) {
                        InterfaceC50694Ocm interfaceC50694OcmAYU = interfaceC50695Ocn.AYU();
                        C24750yX.A0F(interfaceC50694OcmAYU);
                        ImmutableList immutableListB0t = interfaceC50694OcmAYU.B0t();
                        if (immutableListB0t.size() != ((List) this.A01).size()) {
                            C18960nH.A0P("NMLMLRemoteModelVersionFetcher", "# of models requested and received are different. requested %d . received %d", AnonymousClass001.A1a(Integer.valueOf(((List) this.A02).size()), immutableListB0t.size()));
                        }
                        arrayListA0t = AnonymousClass001.A0t();
                        arrayListA0t2 = AnonymousClass001.A0t();
                        arrayListA0t3 = AnonymousClass001.A0t();
                        C4GG c4ggA0e4 = C18N.A0e(immutableListB0t);
                        while (c4ggA0e4.hasNext()) {
                            InterfaceC50813Oeh interfaceC50813Oeh = (InterfaceC50813Oeh) c4ggA0e4.next();
                            if (interfaceC50813Oeh.getName() != null) {
                                String name = interfaceC50813Oeh.getName();
                                C24750yX.A0F(name);
                                VersionedCapability versionedCapabilityFromServerValue3 = VersionedCapability.fromServerValue(name);
                                if (versionedCapabilityFromServerValue3 != null) {
                                    arrayListA0t.add(versionedCapabilityFromServerValue3);
                                    AnonymousClass001.A1J(arrayListA0t3, interfaceC50813Oeh.getVersion());
                                    NiZ niZ = (NiZ) this.A03;
                                    arrayListA0t2.add(Boolean.valueOf(niZ.A00.AEp(versionedCapabilityFromServerValue3, interfaceC50813Oeh.ApM())));
                                    MQD mqd = niZ.A01;
                                    MH8 mh8 = interfaceC50813Oeh.BVR() ? MH8.ARD : MH8.NMLML;
                                    SharedPreferences.Editor editorEdit2 = mqd.A00.edit();
                                    editorEdit2.putString(versionedCapabilityFromServerValue3.toServerValue(), mh8.toString());
                                    mqd.A01.put(versionedCapabilityFromServerValue3, mh8);
                                    editorEdit2.apply();
                                }
                            }
                            C18960nH.A0P("NMLMLRemoteModelVersionFetcher", "Not able to convert to VersionedCapability. This should never happen. type: %s", interfaceC50813Oeh.getName());
                        }
                        break;
                    } else {
                        C18960nH.A0G("NMLMLRemoteModelVersionFetcher", "Received Null model versions");
                        return;
                    }
                } else {
                    str2 = "graphql response is empty";
                    C18960nH.A0G("NMLMLRemoteModelVersionFetcher", "graphql response is empty");
                    ((XplatRemoteModelVersionFetchCompletionCallback) this.A00).onFailure(str2);
                    return;
                }
        }
        ((XplatRemoteModelVersionFetchCompletionCallback) this.A00).onSuccess(new XplatModelVersionResponse(arrayListA0t2, arrayListA0t, arrayListA0t3));
    }
}
