package romeoAndJuliet;
import java.util.Scanner;
public class Main {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
			int retry = 0;
			int answer1j = 0;
			int answer2r = 0;
			int answer2j = 0;
			int answer3j = 0;
			int answer4j = 0;
			int answer5j = 0;
			int answer6j = 0;
			int answer7j = 0;
			int answer8j = 0;
			int answer9j = 0;
			int answer10j = 0;
			int answer11j = 0;
			int answer12j = 0;
			int answer13j = 0;
			int answer14j = 0;
			int answer3r = 0;
			int answer4r = 0;
			int answer5r = 0;
			int answer6r = 0;
			int answer7r = 0;
			int answer8r = 0;
			int answer9r = 0;
			int answer10r = 0;
			int answer11r = 0;
			int answer12r = 0;
			int answer13r = 0;
			int answer14r = 0;
			Scanner sc = new Scanner (System.in);
			int done = 0;
			while (done == 0) {
				System.out.println("Pick your character : 1 for Romeo, or 2 for Juliet");
				retry = 1;
				int ans = sc.nextInt();
				if(ans == 1) {
					done = 1;
					int answer1r = 0;
					while (answer1r == 0) {
						if (retry == 1) {
							System.out.println("You are Romeo.  There is a party at the Capulet's house, my friend are going, but for I am a Montague, our families are rivals, should I crash it? 1. Yes; 2. No");
							int ans1r = sc.nextInt();
							if(ans1r == 1) {
								System.out.println("As I enter the party - only showing up to look for Rosaline, I make eye contact with a beautiful girl who I have not seen before. I am instantly wooed by her. I wonder if I should go up to her.  1. Introduce myself to her; 2. Stay with my friends");
								answer1r = 1;
								while(answer2r == 0) {
									if (retry == 1){
										int a2r = sc.nextInt();
										if(a2r == 2) {
											answer1r = 0;
											System.out.println("''It is a good idea to stick with my friends'' I think as I see Capulets everywhere.  I don't know her, so she might be a Capulet herself.  1 for return to most recent question, 2 for return to top menu.");
											int failed2r = 0;
											int f2r = sc.nextInt();
											while(failed2r == 0) {
												if (retry == 1){
													if(f2r == 1) {
														failed2r = 1;
														answer2r = 0;
														System.out.println("As I enter the party - only showing up to look for Rosaline, I make eye contact with a beautiful girl who I have not seen before. I am instantly wooed by her. I wonder if I should go up to her.  1. Introduce myself to her; 2. Stay with my friends");
													}
													else if (f2r == 2) {
														done = 0;
														failed2r = 1;
														retry = 0;
														answer2r = 1;
													}
												}
													else {
														break;
														}
											}
										}
										else if (a2r == 1) {
											done = 0;
											System.out.println("We finally meet each other and begin to talk. By the end of the night I am officially in love with this mystery girl whose name is Juliet. I want to kiss her, although we have just met. Do I: 1. Go up and kiss her; 2. or Leave the party");
											//insert question 3
											{{{
											while(answer3r == 0) {
												if (retry == 1){
													int a3r = sc.nextInt();
													if(a3r == 2) {
														//answer1j = 0;
														System.out.println("It isn't exactly polite to kiss strangers, is it?  So, I control myself, and, not knowing when I will see this beautiful girl again, leave the party.  1 for return to most recent question, 2 for return to top menu.");
														int failed3r = 0;
														int f2r = sc.nextInt();
														while(failed3r == 0) {
															if (retry == 1){
																if(f2r == 1) {
																	failed3r = 1;
																	answer3r = 0;
																	System.out.println("We finally meet each other and begin to talk. By the end of the night I am officially in love with this mystery girl whose name is Juliet. I want to kiss her, although we have just met. Do I: 1. Go up and kiss her; 2. or Leave the party");
																}
																else if (f2r == 2) {
																	done = 0;
																	failed3r = 1;
																	retry = 0;
																	answer3r = 1;
																}
															}
																else {
																	break;
																	}
														}
													}
													else if (a3r == 1) {
														done = 0;
														retry = 1;
														System.out.println("Despite the party being over, I can’t find the will to leave Juliet.  Do I: 1. Wait for the all of the guests to leave; 2. Leave myself and scale the wall of the Capulet's orchard");
														//juliet's 4th question
														while(answer4r == 0) {
															if (retry == 1){
																int a4r = sc.nextInt();
																if(a4r == 1) {
																	//answer1j = 0;
																	System.out.println("I meet again with Juliet, but her cousin, Tybalt came up to me and attempted to fight.  I backed off before anyone could get hurt.  1 for return to most recent question, 2 for return to top menu.");
																	int failed4r = 0;
																	int f4r = sc.nextInt();
																	while(failed4r == 0) {
																		if (retry == 1){
																			if(f4r == 1) {
																				failed4r = 1;
																				answer4r = 0;
																				System.out.println("Despite the party being over, I can’t find the will to leave Juliet.  Do I: 1. Wait for the all of the guests to leave; 2. Leave myself and scale the wall of the Capulet's orchard");
																			}
																			else if (f4r == 2) {
																				done = 0;
																				failed4r = 1;
																				retry = 0;
																				answer4r = 1;
																			}
																		}
																			else {
																				break;
																				}
																	}
																}
																else if (a4r == 2) {
																	done = 0;
																	retry = 1;
																	System.out.println("As I hide in hopes to see Juliet again, I hear my friends trying rudely to call out for me and draw me out of my hiding spot.  Should I: 1. Go to my friends; 2. Continue trying to find Juliet");
																	//juliet's 5th question
																	while(answer5r == 0) {
																		if (retry == 1){
																			int a5r = sc.nextInt();
																			if(a5r == 1) {
																				//answer1j = 0;
																				System.out.println("'' It's hopeless anyway,'' I think.  She is a Capulet, and I am a Montague.  Our families hate each other, so it never would have worked out anyway.  1 for return to most recent question, 2 for return to top menu.");
																				int failed5r = 0;
																				int f5r = sc.nextInt();
																				while(failed5r == 0) {
																					if (retry == 1){
																						if(f5r == 1) {
																							failed5r = 1;
																							answer5r = 0;
																							System.out.println("As I hide in hopes to see Juliet again, I hear my friends trying rudely to call out for me and draw me out of my hiding spot.  Should I: 1. Come to them; 2. Continue trying to find Juliet");
																						}
																						else if (f5r == 2) {
																							done = 0;
																							failed5r = 1;
																							retry = 0;
																							answer5r = 1;
																						}
																					}
																						else {
																							break;
																							}
																				}
																			}
																			else if (a5r == 2) {
																				done = 0;
																				retry = 1;
																				System.out.println("From a distance I hear Juliet’s wonderful voice that draws me to her like a siren. I see her on the balcony but I’m not sure if she sees me. ''Juliet!'' I yell out. ''It’s Romeo!'' Should I 1. Climb a tree to be able to speak to Juliet easier; or 2. Stay on the ground");
																				//juliet's 6th question
																				while(answer6r == 0) {
																					if (retry == 1){
																						int a6r = sc.nextInt();
																						if(a6r == 2) {
																							//answer1j = 0;
																							System.out.println("I stay on the ground, to not fall out of the tree.  Unfortunately, Juliet has to yell to be heard.  This yelling awakens Lord Capulet, who comes out hollering at me.  I am scared, so I scale the wall as fast as I can to escape. 1 for return to most recent question, 2 for return to top menu.");
																							int failed6r = 0;
																							int f6r = sc.nextInt();
																							while(failed6r == 0) {
																								if (retry == 1){
																									if(f6r == 1) {
																										failed6r = 1;
																										answer6r = 0;
																										System.out.println("From a distance I hear Juliet’s wonderful voice that draws me to her like a siren. I see her on the balcony but I’m not sure if she sees me. ''Juliet!'' I yell out. ''It’s Romeo!'' Should I 1. Climb a tree to be able to speak to Juliet easier; or 2. Stay on the ground");
																									}
																									else if (f6r == 2) {
																										done = 0;
																										failed6r = 1;
																										retry = 0;
																										answer6r = 1;
																									}
																								}
																									else {
																										break;
																										}
																							}
																						}
																						else if (a6r == 1) {
																							retry = 1;
																							done = 0;
																							System.out.println("Me and Juliet are now talking, with nobody around, face to face. And I want to kiss her again. But before anything can happen, I should tell her who I am and where I come from.  Should I: 1. Tell her between kisses; 2. Run away in shame");
																							//juliet's 7th question
																							while(answer7r == 0) {
																								if (retry == 1){
																									int a7r = sc.nextInt();
																									if(a7r == 2) {
																										System.out.println("Being around the girl of my dreams is just too much.  I am a Montague, and therefore her enemy.  I feel that I have no choice but to run away in shame. 1 for return to most recent question, 2 for return to top menu.");
																										int failed7r = 0;
																										int f7r = sc.nextInt();
																										while(failed7r == 0) {
																											if (retry == 1){
																												if(f7r == 1) {
																													failed7r = 1;
																													answer7r = 0;
																													System.out.println("Me and Juliet are now talking, with nobody around, face to face. And I want to kiss her again. But before anything can happen, I should tell her who I am and where I come from.  Should I: 1. Tell her between kisses; 2. Run away in shame");
																												}
																												else if (f7r == 2) {
																													done = 0;
																													failed7r = 1;
																													retry = 0;
																													answer7r = 1;
																												}
																											}
																												else {
																													break;
																													}
																										}
																									}
																									else if (a7r == 1) {
																										done = 0;
																										retry = 1;
																										System.out.println("Her reaction to me being a Montague wasn’t too bad, if bad at all. I have a crazy idea that I'm not sure I should say out loud. I want to marry Juliet.  Should I ask her? 1. Yes; 2. No.");
																										//juliet's 8th question
																										while(answer8r == 0) {
																											if (retry == 1){
																												int a8r = sc.nextInt();
																												if(a8r == 2) {
																													System.out.println("It would be crazy to propose to someone who you just met tonight, at a party.  You never know what people may turn out to be. 1 for return to most recent question, 2 for return to top menu.");
																													int failed8r = 0;
																													int f8r = sc.nextInt();
																													while(failed8r == 0) {
																														if (retry == 1){
																															if(f8r == 1) {
																																failed8r = 1;
																																answer8r = 0;
																																System.out.println("Her reaction to me being a Montague wasn’t too bad, if bad at all. I have a crazy idea that I'm not sure I should say out loud. I want to marry Juliet.  Should I ask her? 1. Yes; 2. No.");
																															}
																															else if (f8r == 2) {
																																done = 0;
																																failed8r = 1;
																																retry = 0;
																																answer8r = 1;
																															}
																														}
																															else {
																																break;
																																}
																													}
																												}
																												else if (a8r == 1) {
																													done = 0;
																													retry = 1;
																													System.out.println("A mere few hours after being married by Friar Laurence, I see a fight stirring between Mercutio and Tybalt.  Do I: 1. Not react.  They are always at each other's throats; 2. Try to break up the fight.");
																													//juliet's 9th question
																													while(answer9r == 0) {
																														if (retry == 1){
																															int a9r = sc.nextInt();
																															if(a9r == 1) {
																																System.out.println ("''Oh, they're always getting at one another about something or another''  I think.  ''I'm sure that it'll sort itself out.''  1 for return to most recent question, 2 for return to top menu.");
																																int failed9r = 0;
																																int f9r = sc.nextInt();
																																while(failed9r == 0) {
																																	if (retry == 1){
																																		if(f9r == 1) {
																																			failed9r = 1;
																																			answer9r = 0;
																																			System.out.println("A mere few hours after being married by Friar Laurence, I see a fight stirring between Mercutio and Tybalt.  Do I: 1. Not react.  They are always at each other's throats; 2. Try to break up the fight.");
																																		}
																																		else if (f9r == 2) {
																																			done = 0;
																																			failed9r = 1;
																																			retry = 0;
																																			answer9r = 1;
																																		}
																																	}
																																		else {
																																			break;
																																			}
																																}
																															}
																															else if (a9r == 2) {
																																retry = 1;
																																done = 0;
																																System.out.println("After the fight with Tybalt, Friar Laurence tells me that I am banished from Verona.  Should I be...  1. Ungrateful, wishing that I was dead; 2. Extremely grateful to have avoided the death penalty.");
																																//juliet's 10th question
																																while(answer10r == 0) {
																																	if (retry == 1){
																																		int a10r = sc.nextInt();
																																		if(a10r == 2) {
																																			System.out.println("Most people caught fighting are given the death sentence.  All things considered, I am extremely lucky. 1 for return to most recent question, 2 for return to top menu.");
																																			int failed10r = 0;
																																			int f10r = sc.nextInt();
																																			while(failed10r == 0) {
																																				if (retry == 1){
																																					if(f10r == 1) {
																																						failed10r = 1;
																																						answer10r = 0;
																																						System.out.println("After the fight with Tybalt, Friar Laurence tells me that I am banished from Verona.  Should I be...  1. Ungrateful, wishing that I was dead; 2. Extremely grateful to have avoided the death penalty.");
																																					}
																																					else if (f10r == 2) {
																																						done = 0;
																																						failed10r = 1;
																																						retry = 0;
																																						answer10r = 1;
																																					}
																																				}
																																					else {
																																						break;
																																						}
																																			}
																																		}
																																		else if (a10r == 1) {
																																			retry = 1;
																																			done = 0;
																																			System.out.println("My servant runs up to me with important news, ''Juliet is dead!'' he screams.  What shall I do?  1. Make plans to join my wife; 2. Make plans to see Friar Laurence.");
																																			//juliet's 11th question
																																			while(answer11r == 0) {
																																				if (retry == 1){
																																					int a11r = sc.nextInt();
																																					if(a11r == 2) {
																																						System.out.println("I make plans to see Friar Laurence.  He tells me that it is all part of a plan to smuggle Juliet out of Verona.  The plan succeeds, and I get to live happily with her.  1 for return to most recent question, 2 for return to top menu.");
																																						int failed11r = 0;
																																						int f11r = sc.nextInt();
																																						while(failed11r == 0) {
																																							if (retry == 1){
																																								if(f11r == 1) {
																																									failed11r = 1;
																																									answer11r = 0;
																																									System.out.println("My servant runs up to me with important news, ''Juliet is dead!'' he screams.  What shall I do?  1. Make plans to join my wife; 2. Make plans to see Friar Laurence.");
																																								}
																																								else if (f11r == 2) {
																																									done = 0;
																																									failed11r = 1;
																																									retry = 0;
																																									answer11r = 1;
																																								}
																																							}
																																								else {
																																									break;
																																									}
																																						}
																																					}
																																					else if (a11r == 1) {
																																						done = 0;
																																						retry = 1;
																																						System.out.println("I am so lost without Juliet, I need to be with her.  Should I: 1. Buy poison to see Juliet in Heaven; 2. Talk to Friar Laurence, maybe think of something less destructive.");
																																						//juliet's 12th question
																																						while(answer12r == 0) {
																																							if (retry == 1){
																																								int a12r = sc.nextInt();
																																								if(a12r == 2) {
																																									System.out.println("I talk with Friar Laurence, he tells me that I can see her again in a few hours because she isn't really dead.  1 for return to most recent question, 2 for return to top menu.");
																																									int failed12r = 0;
																																									int f12r = sc.nextInt();
																																									while(failed12r == 0) {
																																										if (retry == 1){
																																											if(f12r == 1) {
																																												failed12r = 1;
																																												answer12r = 0;
																																												System.out.println("I am so lost without Juliet, I need to be with her.  Should I: 1. Buy poison to see Juliet in Heaven; 2. Talk to Friar Laurence, maybe think of something less destructive.");
																																											}
																																											else if (f12r == 2) {
																																												done = 0;
																																												failed12r = 1;
																																												retry = 0;
																																												answer12r = 1;
																																											}
																																										}
																																											else {
																																												break;
																																												}
																																									}
																																								}
																																								else if (a12r == 1) {
																																									retry = 1;
																																									done = 0;
																																									System.out.println("When I enter Juliet’s tomb, I see Paris. Should I: 1. Fight him; 2. Sympathise with him");
																																									//juliet's 13th question
																																									while(answer13r == 0) {
																																										if (retry == 1){
																																											int a13r = sc.nextInt();
																																											if(a13r == 2) {
																																												System.out.println("I start to talk with Paris, and we share our pain.  He was, at first, shocked to hear Juliet had a different husband, but we soon became allies, alike in pain. 1 for return to most recent question, 2 for return to top menu.");
																																												int failed13r = 0;
																																												int f13r = sc.nextInt();
																																												while(failed13r == 0) {
																																													if (retry == 1){
																																														if(f13r == 1) {
																																															failed13r = 1;
																																															answer13r = 0;
																																															System.out.println("When I enter Juliet’s tomb, I see Paris. Should I: 1. Fight him; 2. Sympathise with him");
																																														}
																																														else if (f13r == 2) {
																																															done = 0;
																																															failed13r = 1;
																																															retry = 0;
																																															answer13j = 1;
																																														}
																																													}
																																														else {
																																															break;
																																															}
																																												}
																																											}
																																											else if (a13r == 1) {
																																												done = 0;
																																												retry = 1;
																																												System.out.println("After fighting Paris, I take his body, and set it next to Juliet's.  I take my bottle of poison out.  Am I really ready to do this?  1. Yes; 2. No");
																																												//juliet's 14th question
																																			
																																												while(answer14r == 0) {
																																													if (retry == 1){
																																														int a14r = sc.nextInt();
																																														if(a14r == 2) {
																																															System.out.println("I sit, just looking at the poison.  Just sitting, watching, waiting.  Perhaps hours passed, perhaps only seconds.  Just as I was thinking that I ought to drink it now, I heard something stir.  Juliet was awakening!  I could hardly believe my eyes.  She awoke, smiled, and kissed me. 1 for exit program, 2 for return to top menu.");
																																															int failed14r = 0;
																																															int f14r = sc.nextInt();
																																															while(failed14r == 0) {
																																																if (retry == 1){
																																																	if(f14r == 1) {
																																																		failed14r = 1;
																																																		answer14r = 0;
																																																		System.exit(f14r);
																																																	}
																																																	else if (f14r == 2) {
																																																		done = 0;
																																																		failed14r = 1;
																																																		retry = 0;
																																																		answer14r = 1;
																																																	}
																																																}
																																																	else {
																																																		break;
																																																		}
																																															}
																																														}
																																														else if (a14r == 1) {
																																															retry = 1;
																																															done = 0;
																																															System.out.println("I held the small vial in my hands.  I gently uncorked it and downed it all in one gulp.  As I fell to the floor, I felt happy, because I was going to see my love again. 1 for exit program, 2 for return to top menu.");
																																															//code ending the program
																																															int failed14r = 0;
																																															int f14r = sc.nextInt();
																																															while(failed14r == 0) {
																																																if (retry == 1){
																																																	if(f14r == 1) {
																																																		failed14r = 1;
																																																		answer14r = 0;
																																																		System.exit(f14r);
																																																	}
																																																	else if (f14r == 2) {
																																																		done = 0;
																																																		failed14r = 1;
																																																		retry = 0;
																																																		answer14r = 1;
																																																	}
																																																}
																																																	else {
																																																		//break;
																																																		}
																																															}
																																														}
																																														else {
																																															break;
																																															}
																																													}
																																												}
																																											}
																																											}
																																											else {
																																												break;
																																												}
																																										}
																																									}
																																								}
																																								
																																								else {
																																									break;
																																									}
																																							}
																																						}
																																					}
																																					else {
																																						break;
																																						}
																																				}
																																			}
																																		}
																																		
																																		else {
																																			break;
																																			}
																																	}
																																}
																															}	
																															
																															else {
																																break;
																																}
																														}
																													}
																												}
																												
																												else {
																													break;
																													}
																											}
																										}
																									}
																									else {
																										break;
																										}
																								}
																							}
																						}
																						else {
																							break;
																							}
																					}
																				}
																			}
																			else {
																				break;
																				}
																		}
																	}
																}
																
																else {
																	break;
																	}
															}
														}
													}
													else {
														break;
														}
												}
											}
										}
										/*else {
											break;
											}*/
									}
								}

									}
								
								else if(ans1r == 2){
									int done1r = 1;
									System.out.println("Since our families are rivals, it would be inadvisable to crash their parties.  I continue to miss Rosaline until Mercutio bugs me into going to a different party.  Press 1 to go back to the question.  Press 2 to go back to the beginning.");
									done1r = 1;
									int failed1r = 0;
									int f1r = sc.nextInt();
									while(failed1r == 0) {
										if (retry == 1){
											if(f1r == 1) {
												failed1r = 1;
												answer1r = 0;
												
											}
											else if (f1r == 2) {
												done = 0;
												failed1r = 1;
												retry = 0;
											}					
							}
						}
						
							
						//else {
							//break;
							//}
					}}}
							 
			
					 
					
										}
										else {
											break;}}}
											
							
			

						
								
				
				else if(ans == 2){
						 while (answer1j == 0) {
							 if (retry == 1) {
							 System.out.println("I am Juliet.  Since I am turning 14, the Nurse has told me I have to start looking for a groom. So tonight, family is throwing a party as an opportunity for this guy named Paris to “woo” me. I’m trying to be open to the idea, so I will head down to the party and try to have a little fun.  As I enter the party, I look around to try and find something to do. But as I glance around the room, I lock eyes with a boy who I have never met or even seen before. I am immediately interested in him.  Should I: 1. Go up to him; or 2. Wait to find Paris");
						done = 1;
						int done1j = 0;
						while (done1j == 0) {
							int ans1j = sc.nextInt();
							if(ans1j == 1) {
								System.out.println("We finally properly meet face to face. Romeo is his name.  As the night rolls on, I catch myself falling into a deeper and deeper love with him. Do I: 1. Go find Paris to try to find out who looks better; or 2. Kiss Romeo");
								done1j = 1;
								//done
								while(answer2j == 0) {
									if (retry == 1){
										int a2j = sc.nextInt();
										if(a2j == 1) {
											//answer1j = 0;
											System.out.println("I find Paris, and we talk at the party.  I cannot find Romeo again, he presumably saw me talking with Paris.  I get married two months later, to Paris.  Press 1 to return to most recent question, 2 to return to top menu.");
											int failed2j = 0;
											int f2j = sc.nextInt();
											while(failed2j == 0) {
												if (retry == 1){
													if(f2j == 1) {
														failed2j = 1;
														answer2j = 0;
														System.out.println("We finally properly meet face to face. Romeo is his name.  As the night rolls on, I catch myself falling into a deeper and deeper love with him. Do I: 1. Go find Paris to try to find out who looks better; or 2. Kiss Romeo");
													}
													else if (f2j == 2) {
														done = 0;
														failed2j = 1;
														retry = 0;
														answer2j = 1;
													}
												}
													else {
														break;
														}
											}
										}
										else if (a2j == 2) {
											done = 0;
											retry = 1;
											System.out.println("As I head back to my room after the party, my dad asks me about how things went with Paris.  Do I: 1. Tell him about Romeo; or 2. Lie and say that I couldn't find Paris");
											//here
											//done
											while(answer3j == 0) {
												if (retry == 1){
													int a3j = sc.nextInt();
													if(a3j == 1) {
														//answer1j = 0;
														System.out.println("I tell my dad about Romeo.  To my surprise, he starts to smile.  He sends a page to the Montagues, asking for a meeting.  He comes back from the meeting and tells me that I will be able to see Romeo.  1 for return to most recent question, 2 for return to top menu.");
														int failed3j = 0;
														int f2j = sc.nextInt();
														while(failed3j == 0) {
															if (retry == 1){
																if(f2j == 1) {
																	failed3j = 1;
																	answer3j = 0;
																	System.out.println("As I head back to my room after the party, my dad asks me about how things went with Paris.  Do I: 1. Tell him about Romeo; or 2. Lie and say that I couldn't find Paris");
																}
																else if (f2j == 2) {
																	done = 0;
																	failed3j = 1;
																	retry = 0;
																	answer3j = 1;
																}
															}
																else {
																	break;
																	}
														}
													}
													else if (a3j == 2) {
														done = 0;
														retry = 1;
														System.out.println("Now that I have left the party and am back in my room, I can’t get Romeo’s face out of my head.  With sleep being a long gone dream, I sit outside on the balcony talking to the night. But in the midst of me talking about Romeo only to the moon, I think I hear a noise in the orchard below me.  Do I: 1. Have the my father check the garden; or 2. Continue talking under the assumption that it was nothing more than a small animal that couldn't understand me anyway");
														//juliet's 4th question
														while(answer4j == 0) {
															if (retry == 1){
																int a4j = sc.nextInt();
																if(a4j == 1) {
																	//answer1j = 0;
																	System.out.println("I have my dad look around the orchard, and he finds none other than Romeo himself!  Despite my best efforts, Romeo is banished by the Prince for tresspassing.  1 for return to most recent question, 2 for return to top menu.");
																	int failed4j = 0;
																	int f4j = sc.nextInt();
																	while(failed4j == 0) {
																		if (retry == 1){
																			if(f4j == 1) {
																				failed4j = 1;
																				answer4j = 0;
																				System.out.println("Now that I have left the party and am back in my room, I can’t get Romeo’s face out of my head.  With sleep being a long gone dream, I sit outside on the balcony talking to the night. But in the midst of me talking about Romeo only to the moon, I think I hear a noise in the orchard below me.  Do I: 1. Have the my father check the garden; or 2. Continue talking under the assumption that it was nothing more than a small animal that couldn't understand me anyway");
																			}
																			else if (f4j == 2) {
																				done = 0;
																				failed4j = 1;
																				retry = 0;
																				answer4j = 1;
																			}
																		}
																			else {
																				break;
																				}
																	}
																}
																else if (a4j == 2) {
																	done = 0;
																	retry = 1;
																	System.out.println("Before I begin talking again, I wait to see if the noise was really only a squirrel. In this silence, I hear a sweet familiar voice calling my name. How should I respond? Do I: 1. Call my dad to have this pervert thrown out; or 2. Ask if this person is Romeo");
																	//juliet's 5th question
																	while(answer5j == 0) {
																		if (retry == 1){
																			int a5j = sc.nextInt();
																			if(a5j == 1) {
																				//answer1j = 0;
																				System.out.println("I call to my dad and he searches the garden.  He finds Romeo hiding there.  Despite my best efforts, Romeo is banished for tresspassing. 1 for return to most recent question, 2 for return to top menu.");
																				int failed5j = 0;
																				int f5j = sc.nextInt();
																				while(failed5j == 0) {
																					if (retry == 1){
																						if(f5j == 1) {
																							failed5j = 1;
																							answer5j = 0;
																							System.out.println("Before I begin talking again, I wait to see if the noise was really only a squirrel. In this silence, I hear a sweet familiar voice calling my name. How should I respond? Do I: 1. Call my dad to have this pervert thrown out; or 2. Ask if this person is Romeo");
																						}
																						else if (f5j == 2) {
																							done = 0;
																							failed5j = 1;
																							retry = 0;
																							answer5j = 1;
																						}
																					}
																						else {
																							break;
																							}
																				}
																			}
																			else if (a5j == 2) {
																				done = 0;
																				retry = 1;
																				System.out.println("After getting confirmation that the voice was Romeo, I tell him to climb up to the balcony. The first thing he does is tell me that he is a Montague, and the second thing he does is pull me in and kiss me. Do I 1. Kiss him back; or 2. Slap him across the face");
																				//juliet's 6th question
																				//done
																				while(answer6j == 0) {
																					if (retry == 1){
																						int a6j = sc.nextInt();
																						if(a6j == 2) {
																							//answer1j = 0;
																							System.out.println("I hit him so hard that he falls over backwards off the balcony.  It was his own fault, the nasty Montague, for having kissed me.  1 for return to most recent question, 2 for return to top menu.");
																							int failed6j = 0;
																							int f6j = sc.nextInt();
																							while(failed6j == 0) {
																								if (retry == 1){
																									if(f6j == 1) {
																										failed6j = 1;
																										answer6j = 0;
																										System.out.println("After getting confirmation that the voice was Romeo, I tell him to climb up to the balcony. The first thing he does is tell me that he is a Montague, and the second thing he does is pull me in and kiss me. Do I 1. Kiss him back; or 2. Slap him across the face");
																									}
																									else if (f6j == 2) {
																										done = 0;
																										failed6j = 1;
																										retry = 0;
																										answer6j = 1;
																									}
																								}
																									else {
																										break;
																										}
																							}
																						}
																						else if (a6j == 1) {
																							retry = 1;
																							done = 0;
																							System.out.println("''Will you marry me?'' Romeo asks. If we get married our family's differences couldn’t pull us apart.  Do I 1. Agree to marry; or 2. Run away screaming");
																							//juliet's 7th question
																							//done
																							while(answer7j == 0) {
																								if (retry == 1){
																									int a7j = sc.nextInt();
																									if(a7j == 2) {
																										System.out.println("This is all happening so fast!  I feel so overwhelmed that I just can't cope!  I run to my dad screaming incoherently.  He wakes up with a start, and after I explain the situation to him, he sets up a meeting with Lord Montague.  After the meeting, I was allowed to see Romeo more often.  1 for return to most recent question, 2 for return to top menu.");
																										int failed7j = 0;
																										int f7j = sc.nextInt();
																										while(failed7j == 0) {
																											if (retry == 1){
																												if(f7j == 1) {
																													failed7j = 1;
																													answer7j = 0;
																													System.out.println("''Will you marry me?'' Romeo asks. If we get married our family's differences couldn’t pull us apart.  Do I 1. Agree to marry; or 2. Run away screaming");
																												}
																												else if (f7j == 2) {
																													done = 0;
																													failed7j = 1;
																													retry = 0;
																													answer7j = 1;
																												}
																											}
																												else {
																													break;
																													}
																										}
																									}
																									else if (a7j == 1) {
																										done = 0;
																										retry = 1;
																										System.out.println("The night after getting married to Romeo, I hear about Tybalt's death and that my husband killed him.  Romeo has been banished from Verona for his actions.  Should I forgive Romeo? 1. Yes; 2. No");
																										//juliet's 8th question
																										//done
																										while(answer8j == 0) {
																											if (retry == 1){
																												int a8j = sc.nextInt();
																												if(a8j == 2) {
																													System.out.println("I choose not to forgive Romeo.  He is banished, and good riddence to him.  Pretty faces with evil hearts have no place in my life!  1 for return to most recent question, 2 for return to top menu.");
																													int failed8j = 0;
																													int f8j = sc.nextInt();
																													while(failed8j == 0) {
																														if (retry == 1){
																															if(f8j == 1) {
																																failed8j = 1;
																																answer8j = 0;
																																System.out.println("The night after getting married to Romeo, I hear about Tybalt's death and that my husband killed him. Should I forgive Romeo? 1. Yes; 2. No");
																															}
																															else if (f8j == 2) {
																																done = 0;
																																failed8j = 1;
																																retry = 0;
																																answer8j = 1;
																															}
																														}
																															else {
																																break;
																																}
																													}
																												}
																												else if (a8j == 1) {
																													done = 0;
																													retry = 1;
																													System.out.println("I guess in an act to try and cheer me up, my dad set up a marriage for me and Paris, but I’m already married to Romeo. Do I 1. Marry Paris despite my pre-existing marriage; or talk to Friar Laurence");
																													//juliet's 9th question
																													//done
																													while(answer9j == 0) {
																														if (retry == 1){
																															int a9j = sc.nextInt();
																															if(a9j == 1) {
																																System.out.println("I have the marriage a few days after Romeo is banished.  Everything about it feels so wrong.  I hadn't even spent more than two nights with my true love, yet now I was being shipped off with Paris.  1 for return to most recent question, 2 for return to top menu.");
																																int failed9j = 0;
																																int f9j = sc.nextInt();
																																while(failed9j == 0) {
																																	if (retry == 1){
																																		if(f9j == 1) {
																																			failed9j = 1;
																																			answer9j = 0;
																																			System.out.println("I guess in an act to try and cheer me up, my dad set up a marriage for me and Paris, but I’m already married to Romeo. Do I 1. Marry Paris despite my pre-existing marriage; or talk to Friar Laurence");
																																		}
																																		else if (f9j == 2) {
																																			done = 0;
																																			failed9j = 1;
																																			retry = 0;
																																			answer9j = 1;
																																		}
																																	}
																																		else {
																																			break;
																																			}
																																}
																															}
																															else if (a9j == 2) {
																																retry = 1;
																																done = 0;
																																System.out.println("I speak to Friar Laurence, and he advises that I take a mysterious potion that will all but kill me, then I will wake up after 42 hours.  Do I go with his plan? 1. Yes; 2. No");
																																//juliet's 10th question
																																//done
																																while(answer10j == 0) {
																																	if (retry == 1){
																																		int a10j = sc.nextInt();
																																		if(a10j == 2) {
																																			System.out.println("I think that there are too many things that could go wrong with this plan.  I accept the potion, but secretly start forming my own plans. 1 for return to most recent question, 2 for return to top menu.");
																																			int failed10j = 0;
																																			int f10j = sc.nextInt();
																																			while(failed10j == 0) {
																																				if (retry == 1){
																																					if(f10j == 1) {
																																						failed10j = 1;
																																						answer10j = 0;
																																						System.out.println("I speak to Friar Laurence, and he advises that I take a mysterious potion that will all but kill me, then I will wake up after 42 hours.  Do I go with his plan? 1. Yes; 2. No");
																																					}
																																					else if (f10j == 2) {
																																						done = 0;
																																						failed10j = 1;
																																						retry = 0;
																																						answer10j = 1;
																																					}
																																				}
																																					else {
																																						break;
																																						}
																																			}
																																		}
																																		else if (a10j == 1) {
																																			retry = 1;
																																			done = 0;
																																			System.out.println("I have to go along with this plan if I want to be with Romeo, and in order to increase the odds of the plan actually working, I need to agree to marry Paris.  Do I: 1. Lie to my dad by saying that I will marry Paris; or 2. Attempt to run away from my marriage");
																																			//juliet's 11th question
																																			//done
																																			while(answer11j == 0) {
																																				if (retry == 1){
																																					int a11j = sc.nextInt();
																																					if(a11j == 2) {
																																						System.out.println("I attempt to escape out my balcony the night before my wedding.  I am caught halfway down to the ground and am forced to marry Paris against my will.  1 for return to most recent question, 2 for return to top menu.");
																																						int failed11j = 0;
																																						int f11j = sc.nextInt();
																																						while(failed11j == 0) {
																																							if (retry == 1){
																																								if(f11j == 1) {
																																									failed11j = 1;
																																									answer11j = 0;
																																									System.out.println("I have to go along with this plan if I want to be with Romeo, and in order to increase the odds of the plan actually working, I need to agree to marry Paris.  Do I: 1. Lie to my dad by saying that I will marry Paris; or 2. Attempt to run away from my marriage");
																																								}
																																								else if (f11j == 2) {
																																									done = 0;
																																									failed11j = 1;
																																									retry = 0;
																																									answer11j = 1;
																																								}
																																							}
																																								else {
																																									break;
																																									}
																																						}
																																					}
																																					else if (a11j == 1) {
																																						done = 0;
																																						retry = 1;
																																						System.out.println("''what if the potion actually kills me, or worse, does nothing'' I think to myself.  Should I still take it?  1. Yes; 2. No");
																																						//juliet's 12th question
																																						while(answer12j == 0) {
																																							if (retry == 1){
																																								int a12j = sc.nextInt();
																																								if(a12j == 2) {
																																									System.out.println("I chose not to drink it at the last second.  I was lucky, as Friar Laurence was the one marrying me and Paris this time.  He snuck me out of the Church, and got me all the way out o 1 for return to most recent question, 2 for return to top menu.");
																																									int failed12j = 0;
																																									int f12j = sc.nextInt();
																																									while(failed12j == 0) {
																																										if (retry == 1){
																																											if(f12j == 1) {
																																												failed12j = 1;
																																												answer12j = 0;
																																												System.out.println("''what if the potion actually kills me, or worse, does nothing'' I think to myself.  Should I still take it?  1. Yes; 2. No");
																																											}
																																											else if (f12j == 1) {
																																												done = 0;
																																												failed12j = 1;
																																												retry = 0;
																																												answer12j = 1;
																																											}
																																										}
																																											else {
																																												break;
																																												}
																																									}
																																								}
																																								else if (a12j == 1) {
																																									retry = 1;
																																									done = 0;
																																									System.out.println("After I awake from my potion induced sleep, I am met with Friar Laurence yelling to me and shouting that we have to leave the tomb.  I don’t understand what is happening.  Do I: 1. Leave the tomb with Friar Laurence; or 2. Stay in the tomb alone");
																																									//juliet's 13th question
																																									//done
																																									while(answer13j == 0) {
																																										if (retry == 1){
																																											int a13j = sc.nextInt();
																																											if(a13j == 1) {
																																												System.out.println("In my confusion, I see Romeo and Paris lying dead on the floor.  I stumble after Friar Laurence, following him out of Verona.  I am left in a nunnery.  By the time I am fully able to comprehend what just happened, I am nowhere near anything that could allow me to go to my Romeo, now on his journey to heaven.  1 for return to most recent question, 2 for return to top menu.");
																																												int failed13j = 0;
																																												int f13j = sc.nextInt();
																																												while(failed13j == 0) {
																																													if (retry == 1){
																																														if(f13j == 1) {
																																															failed13j = 1;
																																															answer13j = 0;
																																															System.out.println("After I awake from my potion induced sleep, I am met with Friar Laurence yelling to me and shouting that we have to leave the tomb.  I don’t understand what is happening.  Do I: 1. Leave the tomb with Friar Laurence; or 2. Stay in the tomb alone");
																																														}
																																														else if (f13j == 2) {
																																															done = 0;
																																															failed13j = 1;
																																															retry = 0;
																																															answer13j = 1;
																																														}
																																													}
																																														else {
																																															break;
																																															}
																																												}
																																											}
																																											else if (a13j == 2) {
																																												done = 0;
																																												retry = 1;
																																												System.out.println("When I finally fully process what Friar Laurence was yelling about, I look down and see a bloodied Paris and a dead Romeo. Friar Laurence left the tomb.  Do I 1. Join Romeo; or 2. Alert the townspeople to what had happened");
																																												//juliet's 14th question
																																												//done
																																												while(answer14j == 0) {
																																													if (retry == 1){
																																														int a14j = sc.nextInt();
																																														if(a14j == 2) {
																																															System.out.println("The townspeople are terrified, for they thought that I had died.  Everybody followed me to the tomb, where Friar Laurence told them the story that happened.  1 for exit program, 2 for return to top menu.");
																																															int failed14j = 0;
																																															int f14j = sc.nextInt();
																																															while(failed14j == 0) {
																																																if (retry == 1){
																																																	if(f14j == 1) {
																																																		failed14j = 1;
																																																		answer14j = 0;
																																																		System.exit(f14j);
																																																	}
																																																	else if (f14j == 2) {
																																																		done = 0;
																																																		failed14j = 1;
																																																		retry = 0;
																																																		answer14j = 1;
																																																	}
																																																}
																																																	else {
																																																		break;
																																																		}
																																															}
																																														}
																																														else if (a14j == 1) {
																																															retry = 1;
																																															done = 0;
																																															System.out.println("I see Romeo's dagger, still in its sheathe.  I take it and stab myself with it multiple times.  Lying on the ground, my last thought was how much I missed Romeo, and how I would be spending eternity with him.  Despite everything that happened, I was still happy, in my final moments. 1 for exit program, 2 for return to top menu.");
																																															//code ending the program
																																															int failed14j = 0;
																																															int f14j = sc.nextInt();
																																															while(failed14j == 0) {
																																																if (retry == 1){
																																																	if(f14j == 1) {
																																																		failed14j = 1;
																																																		answer14j = 0;
																																																		System.exit(f14j);
																																																	}
																																																	else if (f14j == 2) {
																																																		done = 0;
																																																		failed14j = 1;
																																																		retry = 0;
																																																		answer14j = 1;
																																																	}
																																																}
																																																	else {
																																																		//break;
																																																		}
																																															}
																																														}
																																														else {
																																															break;
																																															}
																																													}
																																												}
																																											}
																																											}
																																											else {
																																												break;
																																												}
																																										}
																																									}
																																								}
																																								
																																								else {
																																									break;
																																									}
																																							}
																																						}
																																					}
																																					else {
																																						break;
																																						}
																																				}
																																			}
																																		}
																																		
																																		else {
																																			break;
																																			}
																																	}
																																}
																															}	
																															
																															else {
																																break;
																																}
																														}
																													}
																												}
																												
																												else {
																													break;
																													}
																											}
																										}
																									}
																									else {
																										break;
																										}
																								}
																							}
																						}
																						else {
																							break;
																							}
																					}
																				}
																			}
																			else {
																				break;
																				}
																		}
																	}
																}
																
																else {
																	break;
																	}
															}
														}
													}
													else {
														break;
														}
												}
											}
										}
										else {
											break;
											}
									}
								}
							else if(ans1j == 2){
								System.out.println("''This is what my parents want me to do'', I think.  I continue on to get married to Paris, have three kids, and live a long, moderately happy life.  Sometimes, though, I think that I could have had something with that random boy at the party.  Press 1 to go back to the question.  Press 2 to go back to the beginning.");
								done1j = 1;
								int failed1j = 0;
								int f1j = sc.nextInt();
								while(failed1j == 0) {
									if (retry == 1){
										if(f1j == 1) {
											failed1j = 1;
											answer1j = 0;
										}
										else if (f1j == 2) {
											done = 0;
											failed1j = 1;
											retry = 0;
										}
									}
								}
								
							}
						}
						}
							
						else {
							break;
							}
							 }
							 }	
					 }
					 
					 {
					 }}}
				
	