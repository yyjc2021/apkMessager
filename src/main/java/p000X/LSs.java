package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.messaging.business.informationidentify.model.PIIQuestion;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public final class LSs extends C62082rd {
    public static final String __redex_internal_original_name = "PIIQuestionListFragment";
    public int A00;
    public int A01;
    public C58462jc A02;
    public C48342Mzd A03;
    public LM7 A04;
    public String A05;
    public boolean A06;
    public RecyclerView A07;
    public ImmutableList A08;

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A04 = (LM7) AbstractC272018e.A05(132708);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            ImmutableList.Builder builder = ImmutableList.builder();
            ArrayList parcelableArrayList = bundle2.getParcelableArrayList("PII_QUESTIONS");
            if (parcelableArrayList != null) {
                this.A08 = C1C4.A02(builder, parcelableArrayList);
            }
        }
    }

    public final void A1X(HashMap map) {
        C24750yX.A0G(map, 0);
        LM7 lm7 = this.A04;
        String str = "adapter";
        if (lm7 != null) {
            int i = 0;
            lm7.A08 = false;
            Iterator itA10 = AnonymousClass001.A10(map);
            while (true) {
                if (itA10.hasNext()) {
                    Object next = itA10.next();
                    C24750yX.A0K(next, "null cannot be cast to non-null type kotlin.collections.Map.Entry<*, *>");
                    Object key = ((Map.Entry) next).getKey();
                    C24750yX.A0K(key, "null cannot be cast to non-null type kotlin.String");
                    LM7 lm72 = this.A04;
                    if (lm72 != null) {
                        if (lm72.A07.containsKey(key)) {
                            LM7 lm73 = this.A04;
                            if (lm73 == null) {
                                break;
                            }
                            HashMap map2 = lm73.A06;
                            C24750yX.A0B(map2);
                            map2.put(key, map.get(key));
                            LM7 lm74 = this.A04;
                            if (lm74 == null) {
                                break;
                            } else {
                                lm74.A07.remove(key);
                            }
                        }
                    } else {
                        break;
                    }
                } else {
                    RecyclerView recyclerView = this.A07;
                    str = "recyclerView";
                    if (recyclerView != null) {
                        int childCount = recyclerView.getChildCount();
                        if (childCount < 0) {
                            return;
                        }
                        while (true) {
                            RecyclerView recyclerView2 = this.A07;
                            if (recyclerView2 != null) {
                                if (recyclerView2.getChildAt(i) != null) {
                                    RecyclerView recyclerView3 = this.A07;
                                    if (recyclerView3 != null) {
                                        C44C c44cA0n = recyclerView3.A0n(recyclerView3.getChildAt(i));
                                        if (c44cA0n != null) {
                                            switch (c44cA0n.A01) {
                                                case 0:
                                                case 2:
                                                case 3:
                                                case 4:
                                                case 5:
                                                    LMD lmd = (LMD) c44cA0n;
                                                    Object obj = map.get(lmd.A0A.A02);
                                                    C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.String");
                                                    String str2 = (String) obj;
                                                    if (str2 != null) {
                                                        lmd.A0D.A04();
                                                        lmd.A0A(false, str2);
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    LMB lmb = (LMB) c44cA0n;
                                                    lmb.A0B((HashMap) map.get(lmb.A03.A02));
                                                    break;
                                                case 6:
                                                    LMC lmc = (LMC) c44cA0n;
                                                    lmc.A0B((HashMap) map.get(lmc.A07.A02));
                                                    break;
                                            }
                                        }
                                    }
                                }
                                if (i == childCount) {
                                    return;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public final boolean A1Y() {
        HashMap map;
        PIIQuestion pIIQuestion;
        HashMap map2;
        String str;
        HashMap mapA0w;
        LM7 lm7 = this.A04;
        String str2 = "adapter";
        if (lm7 != null) {
            lm7.A08 = true;
            RecyclerView recyclerView = this.A07;
            if (recyclerView != null) {
                int childCount = recyclerView.getChildCount();
                if (childCount >= 0) {
                    int i = 0;
                    while (true) {
                        RecyclerView recyclerView2 = this.A07;
                        if (recyclerView2 != null) {
                            if (recyclerView2.getChildAt(i) != null) {
                                RecyclerView recyclerView3 = this.A07;
                                if (recyclerView3 != null) {
                                    C44C c44cA0n = recyclerView3.A0n(recyclerView3.getChildAt(i));
                                    if (c44cA0n != null) {
                                        switch (c44cA0n.A01) {
                                            case 0:
                                            case 2:
                                            case 3:
                                            case 4:
                                            case 5:
                                                LMD lmd = (LMD) c44cA0n;
                                                boolean zA0B = lmd.A0B(true);
                                                LM7 lm72 = this.A04;
                                                if (!zA0B) {
                                                    if (lm72 == null) {
                                                        break;
                                                    } else {
                                                        map = lm72.A07;
                                                        pIIQuestion = lmd.A0A;
                                                        map.remove(pIIQuestion.A02);
                                                        break;
                                                    }
                                                } else if (lm72 == null) {
                                                    break;
                                                } else {
                                                    map2 = lm72.A07;
                                                    C24750yX.A0B(map2);
                                                    str = lmd.A0A.A02;
                                                    mapA0w = AnonymousClass001.A0w();
                                                    mapA0w.put("type", "text");
                                                    AbstractC93744aC.A1M(lmd.A0D.getText(), "text", mapA0w);
                                                    map2.put(str, mapA0w);
                                                    break;
                                                }
                                            case 1:
                                                LMB lmb = (LMB) c44cA0n;
                                                boolean zA0C = lmb.A0C(true);
                                                LM7 lm73 = this.A04;
                                                if (!zA0C) {
                                                    if (lm73 == null) {
                                                        break;
                                                    } else {
                                                        map = lm73.A07;
                                                        pIIQuestion = lmb.A03;
                                                        map.remove(pIIQuestion.A02);
                                                        break;
                                                    }
                                                } else if (lm73 == null) {
                                                    break;
                                                } else {
                                                    map2 = lm73.A07;
                                                    C24750yX.A0B(map2);
                                                    str = lmb.A03.A02;
                                                    mapA0w = lmb.A0A();
                                                    map2.put(str, mapA0w);
                                                    break;
                                                }
                                            case 6:
                                                LMC lmc = (LMC) c44cA0n;
                                                boolean zA0C2 = lmc.A0C(true);
                                                LM7 lm74 = this.A04;
                                                if (!zA0C2) {
                                                    if (lm74 == null) {
                                                        break;
                                                    } else {
                                                        map = lm74.A07;
                                                        pIIQuestion = lmc.A07;
                                                        map.remove(pIIQuestion.A02);
                                                        break;
                                                    }
                                                } else if (lm74 == null) {
                                                    break;
                                                } else {
                                                    map2 = lm74.A07;
                                                    C24750yX.A0B(map2);
                                                    str = lmc.A07.A02;
                                                    mapA0w = lmc.A0A();
                                                    map2.put(str, mapA0w);
                                                    break;
                                                }
                                        }
                                    }
                                }
                            }
                            if (i != childCount) {
                                i++;
                            }
                        }
                    }
                    C24750yX.A0O(str2);
                } else {
                    LM7 lm75 = this.A04;
                    if (lm75 != null) {
                        int size = lm75.A07.size();
                        ImmutableList immutableList = this.A08;
                        if (immutableList != null) {
                            return size == immutableList.size();
                        }
                        str2 = "questionLists";
                    }
                    C24750yX.A0O(str2);
                }
            }
            C24750yX.A0O("recyclerView");
        } else {
            C24750yX.A0O(str2);
        }
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(965862747);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e064e, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(R.id._name_removed__res_0x7f0b0bf2);
        C24750yX.A0K(viewFindViewById, AbstractC22351AkC.A00(656));
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.A07 = recyclerView;
        if (recyclerView != null) {
            recyclerView.A1G(new LinearLayoutManager(getContext()));
            LM7 lm7 = this.A04;
            String str = "adapter";
            if (lm7 != null) {
                lm7.A09 = this.A06;
                C0M4 c0m4 = lm7.A0A;
                if (((C48174MvI) c0m4.get()).A05 && ((C48174MvI) c0m4.get()).A00) {
                    lm7.A09 = true;
                }
                LM7 lm72 = this.A04;
                if (lm72 != null) {
                    String str2 = this.A05;
                    C58462jc c58462jc = this.A02;
                    int i = this.A00;
                    int i2 = this.A01;
                    lm72.A05 = str2;
                    lm72.A02 = c58462jc;
                    lm72.A00 = i;
                    lm72.A01 = i2;
                    ImmutableList immutableList = this.A08;
                    if (immutableList == null) {
                        str = "questionLists";
                    } else {
                        lm72.A04 = immutableList;
                        RecyclerView recyclerView2 = this.A07;
                        if (recyclerView2 != null) {
                            recyclerView2.A19(lm72);
                            LM7 lm73 = this.A04;
                            if (lm73 != null) {
                                lm73.A03 = this.A03;
                                C0DX.A08(720763386, iA02);
                                return viewInflate;
                            }
                        }
                        C24750yX.A0O("recyclerView");
                    }
                }
            }
            C24750yX.A0O(str);
        } else {
            C24750yX.A0O("recyclerView");
        }
        throw C0RU.createAndThrow();
    }
}
